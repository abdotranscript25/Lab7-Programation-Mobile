# Lab7-Programation-Mobile - StarsGallery

##   Description
Application Android réalisée dans le cadre du Lab 7 de développement mobile.  
Elle permet d'afficher une galerie de stars (personnalités célèbres) avec leurs images, notes, et permet de filtrer la liste par nom, de modifier les notes et de partager l'application.

##   Fonctionnalités
- **Splash Screen animé** : Écran d'accueil avec animations (rotation, réduction, translation, disparition)
- **Liste des stars** : Affichage sous forme de RecyclerView avec images circulaires
- **Recherche dynamique** : Filtrage en temps réel via SearchView
- **Modification des notes** : Popup avec RatingBar pour modifier la note d'une star
- **Partage** : Bouton pour partager l'application via les apps installées

##   Technologies utilisées
- **Langage** : Java
- **SDK minimum** : API 24 (Android 7.0)
- **RecyclerView** : Version moderne et performante de ListView
- **Glide** : Chargement d'images depuis les ressources locales
- **CircleImageView** : Affichage des images en forme de cercle
- **SearchView** : Barre de recherche dans la Toolbar
- **Filterable** : Interface pour le filtrage dynamique
- **AlertDialog** : Popup personnalisé pour la modification des notes
- **ShareCompat** : Partage de l'application

##   Concepts clés abordés

| Concept | Rôle |
|---------|------|
| **RecyclerView** | Afficher une liste d'éléments de manière performante |
| **ViewHolder** | Optimiser l'affichage en évitant de recréer les vues |
| **Adapter personnalisé** | Relier les données à la RecyclerView |
| **LayoutManager** | Définir la disposition (verticale, horizontale, grille) |
| **Glide** | Charger des images efficacement |
| **Filterable** | Permettre le filtrage dynamique de la liste |
| **SearchView** | Barre de recherche dans la Toolbar |
| **AlertDialog** | Boîte de dialogue personnalisée |
| **RatingBar** | Évaluation par étoiles |
| **Singleton** | Une seule instance de StarService |
| **Toolbar** | Barre d'action personnalisée |

##   Démonstration vidéo


https://github.com/user-attachments/assets/5b9c8ec5-9304-47ee-a6ba-b54f68ecb987



##   Structure du projet
- `app/src/main/java/com/example/starsgallery/beans/Star.java` : Modèle de données
- `app/src/main/java/com/example/starsgallery/dao/IDao.java` : Interface générique DAO
- `app/src/main/java/com/example/starsgallery/service/StarService.java` : Singleton (gestion des données)
- `app/src/main/java/com/example/starsgallery/adapter/StarAdapter.java` : Adaptateur RecyclerView avec filtrage
- `app/src/main/java/com/example/starsgallery/ui/SplashActivity.java` : Écran de démarrage animé
- `app/src/main/java/com/example/starsgallery/ui/ListActivity.java` : Liste des stars avec recherche et partage
- `app/src/main/res/layout/activity_splash.xml` : Layout du splash screen
- `app/src/main/res/layout/activity_list.xml` : Layout de la liste avec Toolbar
- `app/src/main/res/layout/star_item.xml` : Layout d'un item
- `app/src/main/res/layout/star_edit_item.xml` : Layout du popup de modification
- `app/src/main/res/menu/menu.xml` : Menu avec recherche et partage

##   Méthodes importantes

| Méthode | Rôle |
|---------|------|
| `onCreateViewHolder()` | Crée une nouvelle ligne (vue + ViewHolder) |
| `onBindViewHolder()` | Remplit une ligne avec les données |
| `getItemCount()` | Retourne le nombre total d'éléments |
| `getFilter().filter()` | Lance le filtrage de la liste |
| `performFiltering()` | Effectue le filtrage (hors UI thread) |
| `publishResults()` | Met à jour l'affichage après filtrage |
| `notifyDataSetChanged()` | Rafraîchit le RecyclerView |
| `setSupportActionBar()` | Configure la Toolbar |
| `ShareCompat.IntentBuilder` | Crée un intent de partage |

##   Auteur
**abdotranscrip25** El Hachimi Abdelhamid - Lab7 Programation Mobile

## 📅 Date de réalisation
Avril 2026
