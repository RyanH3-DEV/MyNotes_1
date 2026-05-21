# Grille de Tests - MyNotes

Ce document présente la liste des tests fonctionnels validés pour vérifier la robustesse et la conformité de l'application MyNotes.

## 1. Tests du parcours principal et persistance (CRUD)

* Test ID : T01
* Composant : Formulaire de saisie (SecondFragment)
* Description : Tenter de sauvegarder une note en laissant le titre ou le contenu vide.
* Résultat attendu : Un message Toast apparaît pour avertir l'utilisateur et l'enregistrement est bloqué.
* Statut : Succès

* Test ID : T02
* Composant : Formulaire de saisie (SecondFragment)
* Description : Remplir le titre, le module, le contenu, choisir une catégorie et cliquer sur Enregistrer.
* Résultat attendu : La note est sauvegardée dans Room, l'écran se ferme et la note s'affiche dans la liste principale.
* Statut : Succès

* Test ID : T03
* Composant : Liste des notes (FirstFragment)
* Description : Cliquer sur une note existante dans la liste.
* Résultat attendu : L'écran de modification s'ouvre avec tous les champs pré-remplis avec les données de la note et le bouton indique Mettre à jour.
* Statut : Succès

* Test ID : T04
* Composant : Formulaire de modification (SecondFragment)
* Description : Modifier le titre d'une note existante et cliquer sur Mettre à jour.
* Résultat attendu : Les modifications sont enregistrées en base de données et l'affichage de la liste est actualisé.
* Statut : Succès

## 2. Tests des filtres et des interactions du menu

* Test ID : T05
* Composant : Barre de recherche (FirstFragment)
* Description : Saisir un mot-clé présent dans le titre d'une note dans la SearchView.
* Résultat attendu : La liste se filtre instantanément pour n'afficher que les notes correspondantes.
* Statut : Succès

* Test ID : T06
* Composant : Filtre Étoile (Menu Principal)
* Description : Cliquer sur l'icône d'étoile dans la barre d'outils supérieure.
* Résultat attendu : L'icône change d'état et la liste s'actualise pour masquer les notes normales et isoler uniquement les favoris.
* Statut : Succès

* Test ID : T07
* Composant : Bouton Favori (NoteAdapter)
* Description : Cliquer sur l'étoile d'une note directement depuis la liste alors que le filtre favori est actif.
* Résultat attendu : La note perd son statut de favori et disparaît immédiatement de l'écran suite à la mise à jour de l'observateur.
* Statut : Succès

## 3. Tests de sécurité et gestion des états (UX)

* Test ID : T08
* Composant : Action de Swipe (FirstFragment)
* Description : Glisser une ligne de note vers la gauche ou la droite de l'écran.
* Résultat attendu : La note est retirée de la liste et de la base de données, et une Snackbar s'affiche en bas avec un bouton Annuler.
* Statut : Succès

* Test ID : T09
* Composant : Option Annuler (Snackbar)
* Description : Cliquer sur le bouton Annuler de la Snackbar après avoir supprimé une note.
* Résultat attendu : La suppression est annulée, la note est ré-insérée dans Room et réapparaît instantanément à sa place d'origine.
* Statut : Succès

* Test ID : T10
* Composant : Dialogue anti-perte (SecondFragment)
* Description : Commencer à taper du texte dans une note puis effectuer le geste de retour arrière du téléphone sans enregistrer.
* Résultat attendu : Une boîte de dialogue MaterialAlertDialog s'ouvre pour demander confirmation avant d'interrompre la saisie.
* Statut : Succès

* Test ID : T11
* Composant : État Vide (FirstFragment)
* Description : Supprimer l'intégralité des notes présentes dans l'application.
* Résultat attendu : La RecyclerView est masquée au profit du conteneur d'état vide affichant l'illustration grise centrée et le texte d'aide.
* Statut : Succès