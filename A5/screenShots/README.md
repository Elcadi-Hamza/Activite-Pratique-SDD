# Rapport de l'Activité Pratique N°5 - systèmes distribués - Oauth2, OIDC, Keycloak
**Réalisé par :** HAMZA ELCADI - GLSID3

---
## Partie 1 : 
**Reference : **  https://www.youtube.com/watch?v=GkdfhMiok3c
### 1. Télécharger Keycloak 19
![https://www.keycloak.org/downloads](0.png) \
![.\kc.sh start-dev](img.png) \
par defaut keycloak travail avec h2 file, but if  you want to work with other dabases 
par exemplel postgress
```shell
kc.bat start-dv
  --db=postgres
  --db-url=jdbc:ostgres://localhost:5432/keycloak
  --db-username=keycloak
  --db-password=keycloak
```
![dashboard](img_1.png) \
creation d'un realm
![creating a realm](img_2.png) \
creation d'un client
![creation de client_01 avec lid app-test](img_3.png) \
la partie de web origin
![login setting phase](img_4.png) \
on specifier ici le lien de front end par exemple `http://localhost:4200`. \
craetion des roles
![CREATION DES ROLES](img_5.png) \
creation des utilisateurs
![img_6.png](img_6.png) \
role mapping
![img_7.png](img_7.png) \
endpoints :
![img_8.png](img_8.png) \




### 2. Démarrer Keycloak
### 3. Créer un compte Admin
### 4. Créer une Realm
### 5. Créer un client à sécuriser
### 6. Créer des utilisateurs
### 7. Créer des rôles
### 8. Affecter les rôles aux utilisateurs
### 9. Avec PostMan :
#### Tester l'authentification avec le mot de passe
#### Analyser les contenus des deux JWT Access Token et Refresh Token
#### Tester l'authentification avec le Refresh Token
#### Tester l'authentification avec Client ID et Client Secret
#### Changer les paramètres des Tokens Access Token et Refresh Token

