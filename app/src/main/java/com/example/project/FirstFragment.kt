package com.example.project

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.MenuHost
import androidx.core.view.MenuProvider
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LiveData
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.project.databinding.FragmentFirstBinding
import com.example.project.model.Note
import com.example.project.ui.adapter.NoteAdapter
import com.example.project.viewmodel.NoteViewModel
import com.example.project.viewmodel.NoteViewModelFactory
import com.google.android.material.snackbar.Snackbar
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
class FirstFragment : Fragment() {

    private var _binding: FragmentFirstBinding? = null
    private val binding get() = _binding!!

    private var isFilterActive = false
    private var currentQuery: String = ""
    private var activeLiveData: LiveData<List<Note>>? = null

    private val noteViewModel: NoteViewModel by viewModels {
        NoteViewModelFactory((requireActivity().application as NoteApplication).repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = NoteAdapter(
            onNoteClick = { note ->
                val bundle = Bundle().apply { putSerializable("note_to_edit", note) }
                findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment, bundle)
            },
            onFavoriteClick = { note ->
                noteViewModel.updateFavorite(note)
            }
        )

        binding.recyclerviewNotes.adapter = adapter
        binding.recyclerviewNotes.layoutManager = LinearLayoutManager(requireContext())

        binding.fabAddNote.setOnClickListener {
            findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment)
        }

        setupSwipeToDelete(adapter)
        manageObservation(adapter)
        setupMenu(adapter)
    }

    private fun setupMenu(adapter: NoteAdapter) {
        val menuHost: MenuHost = requireActivity()
        menuHost.addMenuProvider(object : MenuProvider {
            override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
                menuInflater.inflate(R.menu.menu_main, menu)

                val searchItem = menu.findItem(R.id.action_search)
                val searchView = searchItem.actionView as androidx.appcompat.widget.SearchView

                searchView.setOnQueryTextListener(object : androidx.appcompat.widget.SearchView.OnQueryTextListener {
                    override fun onQueryTextSubmit(query: String?): Boolean = false
                    override fun onQueryTextChange(newText: String?): Boolean {
                        currentQuery = newText ?: ""
                        manageObservation(adapter)
                        return true
                    }
                })
            }

            override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
                return when (menuItem.itemId) {
                    R.id.action_filter_favorites -> {
                        isFilterActive = !isFilterActive
                        menuItem.setIcon(if (isFilterActive) android.R.drawable.btn_star_big_on else android.R.drawable.btn_star_big_off)
                        manageObservation(adapter)
                        true
                    }
                    else -> false
                }
            }
        }, viewLifecycleOwner, Lifecycle.State.RESUMED)
    }

    private fun manageObservation(adapter: NoteAdapter) {
        activeLiveData?.removeObservers(viewLifecycleOwner)

        activeLiveData = if (currentQuery.isEmpty()) {
            noteViewModel.allNotes
        } else {
            noteViewModel.searchNotes("%$currentQuery%")
        }

        activeLiveData?.observe(viewLifecycleOwner) { notes ->
            val finalNotes = if (isFilterActive) {
                notes.filter { it.isFavorite }
            } else {
                notes
            }
            updateUI(finalNotes, adapter)
        }
    }

    private fun updateUI(notes: List<Note>, adapter: NoteAdapter) {
        adapter.submitList(notes)

        val baseTitle = if (isFilterActive) "Favoris" else "Mes Notes"
        requireActivity().title = "$baseTitle (${notes.size})"

        if (notes.isEmpty()) {
            binding.layoutEmptyState.visibility = View.VISIBLE
            binding.recyclerviewNotes.visibility = View.GONE
        } else {
            binding.layoutEmptyState.visibility = View.GONE
            binding.recyclerviewNotes.visibility = View.VISIBLE
        }
    }

    private fun setupSwipeToDelete(adapter: NoteAdapter) {
        val itemTouchHelperCallback = object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT) {
            override fun onMove(r: RecyclerView, v: RecyclerView.ViewHolder, t: RecyclerView.ViewHolder): Boolean = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val position = viewHolder.bindingAdapterPosition
                val noteToDelete = adapter.currentList[position]

                // J'utilise l'identifiant unique pour cibler la bonne ligne
                noteViewModel.delete(noteToDelete.id)

                Snackbar.make(binding.root, "Note supprimée", Snackbar.LENGTH_LONG)
                    .setAction("Annuler") {
                        noteViewModel.insert(noteToDelete)
                    }
                    .show()
            }
        }
        ItemTouchHelper(itemTouchHelperCallback).attachToRecyclerView(binding.recyclerviewNotes)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}