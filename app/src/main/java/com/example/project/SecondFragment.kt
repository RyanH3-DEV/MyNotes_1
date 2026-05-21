package com.example.project

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.core.view.MenuHost
import androidx.core.view.MenuProvider
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.navigation.fragment.findNavController
import com.example.project.databinding.FragmentSecondBinding
import com.example.project.model.Note
import com.example.project.viewmodel.NoteViewModel
import com.example.project.viewmodel.NoteViewModelFactory
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class SecondFragment : Fragment() {

    private var _binding: FragmentSecondBinding? = null
    private val binding get() = _binding!!

    private val noteViewModel: NoteViewModel by viewModels {
        NoteViewModelFactory((requireActivity().application as NoteApplication).repository)
    }

    private val categories = arrayOf("Général", "Travail", "Personnel", "Études")

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSecondBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, categories)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCategory.adapter = adapter

        val noteToEdit = arguments?.getSerializable("note_to_edit") as? Note

        if (noteToEdit != null) {
            binding.editTitle.setText(noteToEdit.title)
            binding.editModule.setText(noteToEdit.module)
            binding.editContent.setText(noteToEdit.content)

            val categoryPosition = categories.indexOf(noteToEdit.category)
            if (categoryPosition >= 0) {
                binding.spinnerCategory.setSelection(categoryPosition)
            }

            binding.buttonSave.text = "Mettre à jour"
            setupDeleteMenu(noteToEdit)
        } else {
            binding.editTitle.requestFocus()
            val imm = requireContext().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.showSoftInput(binding.editTitle, InputMethodManager.SHOW_IMPLICIT)
        }

        val callback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (hasUnsavedChanges(noteToEdit)) {
                    showDiscardDialog()
                } else {
                    isEnabled = false
                    requireActivity().onBackPressedDispatcher.onBackPressed()
                }
            }
        }
        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, callback)

        binding.buttonSave.setOnClickListener {
            val title = binding.editTitle.text.toString().trim()
            val module = binding.editModule.text.toString().trim()
            val content = binding.editContent.text.toString().trim()
            val category = binding.spinnerCategory.selectedItem.toString()

            if (title.isNotEmpty() && content.isNotEmpty()) {
                val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                val currentDate = sdf.format(Date())

                if (noteToEdit != null) {
                    val updatedNote = noteToEdit.copy(
                        title = title,
                        module = module,
                        content = content,
                        category = category,
                        createdAt = "Modifiée le $currentDate"
                    )
                    noteViewModel.update(updatedNote)
                    Toast.makeText(requireContext(), "Note mise à jour", Toast.LENGTH_SHORT).show()
                } else {
                    val newNote = Note(
                        title = title,
                        module = module,
                        content = content,
                        category = category,
                        createdAt = currentDate
                    )
                    noteViewModel.insert(newNote)
                    Toast.makeText(requireContext(), "Note enregistrée", Toast.LENGTH_SHORT).show()
                }

                findNavController().navigateUp()
            } else {
                Toast.makeText(requireContext(), "Merci de remplir le titre et le contenu", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupDeleteMenu(note: Note) {
        val menuHost: MenuHost = requireActivity()
        menuHost.addMenuProvider(object : MenuProvider {
            override fun onCreateMenu(menu: android.view.Menu, menuInflater: android.view.MenuInflater) {
                val deleteItem = menu.add(0, 1, 0, "Supprimer")
                deleteItem.setIcon(android.R.drawable.ic_menu_delete)
                deleteItem.setShowAsAction(android.view.MenuItem.SHOW_AS_ACTION_IF_ROOM)
            }

            override fun onMenuItemSelected(menuItem: android.view.MenuItem): Boolean {
                return if (menuItem.itemId == 1) {
                    showDeleteConfirmationDialog(note)
                    true
                } else {
                    false
                }
            }
        }, viewLifecycleOwner, Lifecycle.State.RESUMED)
    }

    private fun showDeleteConfirmationDialog(note: Note) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Supprimer la note ?")
            .setMessage("Êtes-vous sûr de vouloir supprimer cette note définitivement ?")
            .setNegativeButton("Annuler", null)
            .setPositiveButton("Supprimer") { _, _ ->
                noteViewModel.delete(note.id)
                Toast.makeText(requireContext(), "Note supprimée", Toast.LENGTH_SHORT).show()
                findNavController().navigateUp()
            }
            .show()
    }

    private fun hasUnsavedChanges(originalNote: Note?): Boolean {
        val currentTitle = binding.editTitle.text.toString().trim()
        val currentModule = binding.editModule.text.toString().trim()
        val currentContent = binding.editContent.text.toString().trim()
        val currentCategory = binding.spinnerCategory.selectedItem.toString()

        return if (originalNote == null) {
            currentTitle.isNotEmpty() || currentModule.isNotEmpty() || currentContent.isNotEmpty()
        } else {
            currentTitle != originalNote.title ||
                    currentModule != originalNote.module ||
                    currentContent != originalNote.content ||
                    currentCategory != originalNote.category
        }
    }

    private fun showDiscardDialog() {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Ignorer les modifications ?")
            .setMessage("Vous avez des modifications non enregistrées. Êtes-vous sûr de vouloir quitter ?")
            .setNegativeButton("Annuler", null)
            .setPositiveButton("Quitter") { _, _ ->
                findNavController().navigateUp()
            }
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}