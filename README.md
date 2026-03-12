 Application de Gestion de notes - Spring Boot 

    1-Présentation
Ce projet est une application web de gestion des notes développée avec Spring Boot. Elle permet de gérer le cycle complet des données académiques : étudiants, Unités d'Enseignement (UE) et notes, tout en automatisant les calculs de moyennes et les classements par mérite.

    2-Fonctionnalités Implémentées
* ` Gestion des Étudiants` : Création,modification et suppression des etudiants

* ` Gestion des Matières `: Enregistrement des UEs avec coefficients .

* ` Saisie Sécurisée des Notes` : Enregistrement dans notes .

* ` Gestion d'erreurs conviviale`

* `Système de Résultats ` : Classement général trié par ordre de mérite. Tableau des Admis.

* `Statistiques de classe` : Premier, Dernier, Moyenne de la classe et écart à la moyenne.


     3-Configuration Technique
1.  Java 21 ou supérieur.

2.  MySQL (XAMPP / WAMP / MySQL Server).

3. Maven.

4. Base de Données (.env)
   Le projet utilise un fichier .env à la racine pour la configuration. Assurez-vous qu'il contient :

DATABASE_USERNAME=root
DATABASE_PASSWORD=
DATABASE_URL=jdbc:mysql://localhost:3306/gestion_notes?createDatabaseIfNotExist=true
L'application créera automatiquement la base gestion_notes et les tables au démarrage.

    4-Instructions d'Exécution
* Extraction : Décompresser l'archive kamga_kakeu_marilane_brenda_22V2385.zip.

* Lancement : Ouvrir un terminal dans le dossier et exécuter :
Bash
mvn spring-boot:run

* Accès : Rendez-vous sur http://localhost:8080.

      5-Jeu de données de test (Optionnel)
Pour tester l'application immédiatement avec 5 étudiants de SIGL, 6 matières et 30 notes déjà saisies :

* Ouvrir src/main/resources/application.properties.

* Modifier les lignes suivantes :

spring.sql.init.mode=always

spring.jpa.defer-datasource-initialization=true

spring.jpa.hibernate.ddl-auto=create (à remettre en update après le premier lancement).
le script de test pour la base de donnes c'est le fichier import.sql dans le dossier ressources

* Redémarrer l'application.

      6-Architecture du Code
* model/ : Entités JPA (Etudiant, Matiere, Note) avec contraintes d'intégrité.

* service/ : Logique métier, algorithmes de classement et validation des scores.

* controller/ : Gestion des flux et interception des exceptions pour l'affichage des erreurs.

* templates/ : Interfaces Thymeleaf dynamiques stylisées avec Bootstrap 5.

      7-Auteur
Nom : KAMGA KAKEU MARILANE BRENDA

Matricule : 22V2385

Filière : Master SIGL - Université de Yaoundé I

EU :INF463

Enseignant : Dr.Monthe