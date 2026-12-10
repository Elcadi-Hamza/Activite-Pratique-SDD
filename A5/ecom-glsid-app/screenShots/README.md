# Rapport de l'Activité Pratique N°5 - systèmes distribués - Oauth2, OIDC, Keycloak
**Réalisé par :** HAMZA ELCADI - GLSID3

---
## Partie 1 : 
**Reference : **  https://www.youtube.com/watch?v=GkdfhMiok3c
### 1. Télécharger Keycloak 19
![https://www.keycloak.org/downloads](0.png) \

### 2. Démarrer Keycloak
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
### 3. Créer un compte Admin
![dashboard](img_1.png) \

### 4. Créer une Realm
![creating a realm](img_2.png) \
### 5. Créer un client à sécuriser
![creation de client_01 avec lid app-test](img_3.png) \
la partie de web origin
![login setting phase](img_4.png) \
on specifier ici le lien de front end par exemple `http://localhost:4200`. \
### 7. Créer des rôles
![CREATION DES ROLES](img_5.png) \
### 8. Affecter les rôles aux utilisateurs
![img_6.png](img_6.png) \
role mapping
![img_7.png](img_7.png) \
endpoints :
![img_8.png](img_8.png) \
### 9. Avec PostMan :
#### Tester l'authentification avec le mot de passe
![img_9.png](img_9.png) \
#### Analyser les contenus des deux JWT Access Token et Refresh Token
![img_13.png](img_13.png)
#### Tester l'authentification avec le Refresh Token
![img_10.png](img_10.png) \
#### Tester l'authentification avec Client ID et Client Secret
![img_11.png](img_11.png) \
![img_12.png](img_12.png) \

## Part 2 : Sécuriser une architecture  micro-service Spring Angular avec Keycloak :  
### Part 2.1 : https://www.youtube.com/watch?v=33B_nQgQaSs
#### Inventory-service
on creer un projet java puis un micro service `inventory-service`
avec les dependances :
![alt text](image.png)
on le test
http://localhost:8087/api/products
![img_14.png](img_14.png) \
http://localhost:8087/api/products/P01
![img_15.png](img_15.png) \
#### order-service
![img_16.png](img_16.png) \
http://localhost:8088/api/orders/
![img_17.png](img_17.png) \
http://localhost:8088/api/orders/d939de9c-6d65-43ed-9eee-7dbfcdcd4657
![img_18.png](img_18.png) \

### Part 2.2 : https://www.youtube.com/watch?v=YQRYMKbfJTA
add keycloak
```shell
npm install keycloak-angular keycloak-js
```




