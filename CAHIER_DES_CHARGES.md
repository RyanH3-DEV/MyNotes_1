# Cahier des Charges - MyNotes

## 6.1. Nom de l’application
MyNotes

## 6.2. Contexte
Ce projet est réalisé dans le cadre du module de développement Android avec Kotlin en année B3 Dev à H3 Hitema. L'objectif est de concevoir une application mobile robuste respectant les standards de l'architecture MVVM et la persistance des données.

## 6.3. Besoin utilisateur
Les étudiants manipulent une quantité importante d'informations à travers différents modules de cours. Ils ont besoin d'un outil mobile centralisé pour classer leurs notes par matière, les retrouver instantanément, gérer leurs priorités (favoris) et éviter toute perte de données accidentelle lors de la saisie.

## 6.4. Utilisateurs cibles
* Étudiants en informatique et filières technologiques.
* Apprenants ayant besoin d'organiser leurs révisions par module.

## 6.5. Fonctionnalités principales (P1)
* Saisie et validation : Formulaire de création/modification avec blocage si les champs obligatoires sont vides.
* Affichage dynamique : Liste des notes via une RecyclerView optimisée.
* Persistance locale : Stockage des données dans une base de données locale sécurisée (Room).
* Recherche et filtrage : Filtrage textuel en temps réel et isolation des notes favorites.
* Suppression sécurisée : Action de suppression par glissement (Swipe-to-delete) avec option d'annulation immédiate (Undo).

## 6.6. Fonctionnalités bonus intégrées (P2/P3)
* Auto-focus intelligent : Ouverture automatique du clavier et focus sur le titre à la création d'une note.
* Sécurité anti-perte : Boîte de dialogue de confirmation si l'utilisateur tente de quitter le formulaire alors que des modifications sont en cours.
* Étiquettes de couleur : Système visuel coloré dynamique appliqué sur l'arrière-plan des tags selon la catégorie choisie.

## 6.7. Données manipulées
| Donnée | Type | Description / Champs possibles |
| :--- | :--- | :--- |
| Note | Entité Room | id (Int, clé primaire), title (String), module (String), content (String), category (String), isFavorite (Boolean), createdAt (String) |

## 6.8. Écrans prévus
* Écran de Liste (FirstFragment) : Affiche l'ensemble des notes, intègre la barre de recherche, le filtre favoris, la gestion du swipe et le bouton flottant d'ajout. Gère l'état vide de l'application.
* Écran de Formulaire / Détail (SecondFragment) : Permet la saisie complète d'une note (titre, module, contenu, catégorie) ou la mise à jour d'un élément existant.

## 6.9. Choix techniques
* Langage : Kotlin
* Interface : Layouts XML (ConstraintLayout, LinearLayout), Material Components (FloatingActionButton, Snackbar).
* Architecture : MVVM (Model-View-ViewModel) avec patron de conception Repository.
* Composants Jetpack : Navigation Component, Room Database, LiveData, ViewBinding.

## 6.10. Critères de réussite
* Compilation totale sans erreur ni avertissement critique.
* Persistance complète des données après fermeture et redémarrage de l'application.
* Absence totale de crash sur le parcours utilisateur principal.
* Interface utilisateur fluide, réactive et documentée.