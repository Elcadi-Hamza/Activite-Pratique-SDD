# Activité Pratique N°5 : Systèmes distribués (OAuth2, OIDC, Keycloak)

**Réalisé par :** HAMZA ELCADI - GLSID3

---

## Partie 1 : Keycloak

**Référence :** https://www.youtube.com/watch?v=GkdfhMiok3c

### 1. Télécharger Keycloak 19

Téléchargement depuis https://www.keycloak.org/downloads

![Téléchargement de Keycloak](screenShots/0.png)

### 2. Démarrer Keycloak

On lance Keycloak avec la commande `.\kc.sh start-dev`.

![Démarrage de Keycloak](screenShots/img.png)

Par défaut, Keycloak utilise une base de données H2 (fichier). Pour utiliser une autre base de données, par exemple PostgreSQL :

```shell
kc.bat start-dev
  --db=postgres
  --db-url=jdbc:postgresql://localhost:5432/keycloak
  --db-username=keycloak
  --db-password=keycloak
```

### 3. Créer un compte Admin

![Dashboard](screenShots/img_1.png)

### 4. Créer un Realm

![Création d'un realm](screenShots/img_2.png)

### 5. Créer un client à sécuriser

Création du client avec l'id `app-test`.

![Création du client app-test](screenShots/img_3.png)

Dans la partie **Web origins**, on spécifie le lien du front end, par exemple `http://localhost:4200`.

![Login settings](screenShots/img_4.png)

### 6. Créer des rôles

![Création des rôles](screenShots/img_5.png)

### 7. Affecter les rôles aux utilisateurs

![Utilisateurs](screenShots/img_6.png)

Role mapping :

![Role mapping](screenShots/img_7.png)

Endpoints :

![Endpoints](screenShots/img_8.png)

### 8. Tests avec Postman

#### Authentification avec le mot de passe

![Authentification avec mot de passe](screenShots/img_9.png)

#### Analyse des deux JWT : Access Token et Refresh Token

![Contenu des tokens](screenShots/img_13.png)

#### Authentification avec le Refresh Token

![Authentification avec Refresh Token](screenShots/img_10.png)

#### Authentification avec Client ID et Client Secret

![Client ID et Client Secret 1](screenShots/img_11.png)

![Client ID et Client Secret 2](screenShots/img_12.png)

---

## Partie 2 : Sécuriser une architecture micro-services Spring et Angular avec Keycloak

### Partie 2.1

**Référence :** https://www.youtube.com/watch?v=33B_nQgQaSs

#### inventory-service

On crée un projet Java, puis le micro-service `inventory-service` avec les dépendances suivantes :

![Dépendances](screenShots/image.png)

On le teste :

http://localhost:8087/api/products

![Liste des produits](screenShots/img_14.png)

http://localhost:8087/api/products/P01

![Produit P01](screenShots/img_15.png)

#### order-service

![order-service](screenShots/img_16.png)

http://localhost:8088/api/orders

![Liste des commandes](screenShots/img_17.png)

http://localhost:8088/api/orders/d939de9c-6d65-43ed-9eee-7dbfcdcd4657

![Détail d'une commande](screenShots/img_18.png)

### Partie 2.2

**Référence :** https://www.youtube.com/watch?v=YQRYMKbfJTA

Ajouter Keycloak à Angular :

```shell
npm install keycloak-angular keycloak-js
```

Ensuite, on ajoute les redirect URIs du front end dans Keycloak :

![Redirect URIs 1](screenShots/img_20.png)

![Redirect URIs 2](screenShots/img_21.png)

![Redirect URIs 3](screenShots/img_22.png)

![Redirect URIs 4](screenShots/img_23.png)

![Redirect URIs 5](screenShots/img_24.png)

![Redirect URIs 6](screenShots/img_25.png)