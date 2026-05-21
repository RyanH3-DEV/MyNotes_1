# MyNotes 📝
# Ma vidéo de présentation "https://drive.google.com/file/d/18lXJbo7e5YGEUfiCc3rSgJSaQG8Kc4Qf/view?usp=sharing"
## Présentation
MyNotes est une application Android moderne développée en Kotlin permettant aux étudiants de centraliser, classer et gérer leurs notes de cours par module et par catégorie.

## Besoin utilisateur
L'application répond au besoin des étudiants d'avoir un espace de stockage local pour leurs cours, d'effectuer des recherches rapides avant les examens et de marquer les éléments clés comme favoris, tout en bénéficiant d'une interface sécurisante contre les fausses manipulations.

## Fonctionnalités
* Gestion complète des notes (CRUD) : Ajout, consultation, modification et suppression de notes.
* Persistance des données : Sauvegarde locale automatique via la bibliothèque ORM Room.
* Recherche en temps réel : Filtrage instantané des notes depuis la SearchView de la barre d'outils.
* Filtre Favoris : Isolation rapide des notes importantes via une option dédiée dans le menu.
* Swipe to Delete avec Undo : Suppression par geste intuitif avec possibilité d'annuler instantanément l'action via une Snackbar.
* Expérience utilisateur (UX) soignée :
    * Focus automatique du curseur et déploiement du clavier sur le titre à l'ajout.
    * Alerte de confirmation de perte de données en cas de retour arrière accidentel sur un formulaire modifié.
    * Gestion visuelle de l'état vide (Empty State) avec illustration centrale.
    * Badges de couleur dynamiques pour distinguer les catégories (Travail, Personnel, Études, Général).

## Technologies utilisées
* Langage : Kotlin
* UI : XML (ConstraintLayout, CoordinatorLayout), Material Design Components.
* Persistance : Room Database, SQLite.
* Architecture & Cycle de vie : ViewModel, LiveData, ViewBinding, Navigation Component.

## Architecture
L'application suit une architecture MVVM (Model-View-ViewModel) stricte et découplée :
* model/ : Définition de l'entité de données Note.
* data/local/ : Gestion de la persistance locale (NoteDao, NoteDatabase v2 avec migration).
* repository/ : Couche d'abstraction centralisant l'accès aux données (NoteRepository).
* viewmodel/ : Gestion des états de l'interface et logique métier détachée de la vue.
* ui/ : Fragments d'affichage (FirstFragment, SecondFragment) et activité hôte (MainActivity).
* ui/adapter/ : NoteAdapter utilisant ListAdapter et DiffUtil pour optimiser le rafraîchissement des listes.

## Modèles de données
### Note
* id: Int (Auto-incrémenté, Clé primaire)
* title: String (Obligatoire)
* module: String (Optionnel)
* content: String (Obligatoire)
* category: String (Défaut: "Général")
* isFavorite: Boolean (Défaut: false)
* createdAt: String (Date système automatisée)

## Écrans
1. Écran de liste principale : Regroupe la RecyclerView, la barre de recherche, le filtre d'étoile et le bouton d'action flottant (FAB). Affiche le visuel alternatif si aucune note n'est présente.
2. Écran de saisie / modification : Formulaire comprenant des champs textuels, un composant Spinner pour les catégories et des mécanismes de sécurité pour la saisie.

## Installation et lancement
1. Cloner le dépôt ou importer le projet dans Android Studio.
2. Laisser Gradle synchroniser les dépendances.
3. Lancer l'émulateur ou connecter un appareil physique (Minimum SDK : 26).
4. Cliquer sur Run 'app' (Bouton exécuter vert).

## Limites connues & Améliorations possibles
* Limite : Les données sont strictement locales (effacées si l'application est désinstallée sans sauvegarde système).
* Amélioration 1 : Ajouter un système de tri (par ordre alphabétique ou par date de création).
* Amélioration 2 : Implémenter une passerelle API distante (Retrofit) pour exporter les notes en ligne.

## Auteurs
* Ryan Sebbouh - Étudiant B3 Dev - H3 Hitema