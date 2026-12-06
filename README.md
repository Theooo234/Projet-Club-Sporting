# Projet Club Sporting
## Fonctionnalités

- Ajouter et consulter les adhérents
- Consulter les activités proposées (collectives ou individuelles)
- Consulter les séances et les places disponibles
- Inscrire et désinscrire un adhérent à une séance
- Une séance ne peut pas dépasser sa capacité
- Un adhérent ne peut pas être inscrit deux fois à la même séance

## Technologies

- Java 25
- Eclipse
- Base de données SQLite
- JDBC (driver sqlite-jdbc)

## Lancer le projet

Lancer la classe `fr.club.app.Main`
Les librairies nécessaires sont déjà dans le dossier `lib` , il n'y a normalement rien à installer.

## Base de données

J'ai utilisé SQLite, donc il n'y a pas de serveur à installer ni de mot de passe.

Au premier lancement, le fichier `club.db` est créé automatiquement à la racine du projet avec quelques données de départ (4 activités, 4 séances et 3 adhérents).

Pour repartir de zéro, il suffit de supprimer `club.db` et de relancer le programme.

Tables :

- `adherent` (id, nom, prenom)
- `activite` (id, nom, description, type, nb_joueurs, materiel)
- `seance` (id, activite_id, horaire, capacite_max)
- `inscription` (adherent_id, seance_id)

## Organisation du code

- `fr.club.modele` : les classes métier (Adherent, Activite, ActiviteCollective, ActiviteIndividuelle, Seance)
- `fr.club.dao` : la connexion à la base et les DAO qui contiennent les requêtes SQL
- `fr.club.service` : GestionClub, qui gère le club et fait le lien entre le menu et les DAO
- `fr.club.app` : Main, le menu
- `fr.club.test` : des tests des fonctionnalités , il y en a que j'ai du supprimer apres l'ajout de la BDD

## Remarque

Au lancement, des messages "WARNING" ou des choses qui peuvent appraitre en console je ne savais pas comment les enlever,
mais le projet fonctionne même avec





