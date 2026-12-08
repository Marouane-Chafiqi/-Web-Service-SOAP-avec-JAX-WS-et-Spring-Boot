#Web Service SOAP avec Spring Boot

Dans ce TP, j’ai créé un petit service web SOAP qui gère des comptes bancaires. Il sait faire quatre choses :

- **getComptes** : afficher tous les comptes
- **getCompteById** : chercher un compte par son identifiant
- **createCompte** : créer un compte (`COURANT` ou `EPARGNE`)
- **deleteCompte** : supprimer un compte

## Outils utilisés

Java (JDK 22, projet compilé en Java 17), Spring Boot, Apache CXF, Spring Data JPA, base H2, Lombok, IntelliJ IDEA et SoapUI.

## Comment lancer le projet

1. Ouvrir le dossier dans IntelliJ et attendre le chargement de Maven.
2. Lancer `DemoApplication`.
3. Tester avec SoapUI à partir du WSDL.

- WSDL : http://localhost:8082/services/ws?wsdl
- Console H2 : http://localhost:8082/h2-console (JDBC URL `jdbc:h2:mem:testdb`, utilisateur `sa`, sans mot de passe)

Trois comptes de test sont ajoutés au démarrage. La base est en mémoire : les données disparaissent quand on arrête l’application.

## Organisation du code

- `entities` : le compte et son type
- `repositories` : l’accès à la base de données
- `ws` : le service SOAP
- `config` : la publication du service avec CXF

## Screenshots

<img width="994" height="620" alt="Capture d&#39;écran 2026-12-08 204507" src="https://github.com/user-attachments/assets/8804e0bf-2d07-4e0b-95f1-172ef74c416a" />
<img width="412" height="406" alt="Capture d&#39;écran 2026-12-08 204519" src="https://github.com/user-attachments/assets/40e70b19-da33-4f55-9264-2e3be02e165a" />
<img width="256" height="134" alt="Capture d&#39;écran 2026-12-08 204651" src="https://github.com/user-attachments/assets/d12d27ff-8355-4fb4-8fef-0d40124e1d2e" />
<img width="954" height="502" alt="Capture d&#39;écran 2026-12-08 204735" src="https://github.com/user-attachments/assets/1a194b20-3b76-4952-9bb0-6ea50968bb8b" />
<img width="894" height="478" alt="Capture d&#39;écran 2026-12-08 204817" src="https://github.com/user-attachments/assets/5f8ad9cc-9894-4da2-98e9-99ff58d3c0f7" />
<img width="929" height="505" alt="Capture d&#39;écran 2026-12-08 204909" src="https://github.com/user-attachments/assets/a6132fae-ffc9-48ef-9120-9553f604299e" />
<img width="934" height="498" alt="Capture d&#39;écran 2026-12-08 204935" src="https://github.com/user-attachments/assets/d4003321-04a6-410a-8d55-41a856ba2e57" />



## Ce que j’ai retenu

Avec Spring Boot et CXF, quelques annotations suffisent pour exposer des méthodes Java en SOAP. JPA s’occupe de la base de données et le WSDL est généré automatiquement.
