# Captures d’écran

## 1. Tests gRPC avec BloomRPC

Les appels gRPC ont été testés avec **BloomRPC**, en utilisant le fichier `CompteService.proto`.

- <img width="1907" height="730" alt="add-compte" src="https://github.com/user-attachments/assets/701be43b-ec6b-4865-b338-fd6a99c6b1e6" />
  Test de la méthode `saveCompte` dans BloomRPC : envoi d’un nouveau compte et visualisation de la réponse (compte créé avec un `id` généré).

- <img width="1906" height="669" alt="all-comptes" src="https://github.com/user-attachments/assets/30ed3ed2-1894-471a-bea0-5b1b26af5870" />
  Test de la méthode `allComptes` dans BloomRPC : récupération et affichage de la liste de tous les comptes enregistrés.

- <img width="1907" height="642" alt="compte-by-id" src="https://github.com/user-attachments/assets/fc5dbf79-3819-4ec2-b2b7-4b1b21f782af" />
  Test d’un appel gRPC qui récupère un compte par son identifiant (si le RPC `getCompteById` est implémenté).

### 2. Base de données H2

- <img width="1004" height="506" alt="h2-db" src="https://github.com/user-attachments/assets/e4dd3283-f6af-419a-bad7-2525f91f5f6d" />
  Visualisation des comptes dans la console H2 après les appels gRPC (vérification que les données ont bien été persistées).

### 3. Total des comptes

-  <img width="1914" height="656" alt="total-compte" src="https://github.com/user-attachments/assets/cb61a979-1f7f-44c4-934a-8c496cd78668" />
  Exemple d’affichage d’un calcul ou d’une agrégation (par exemple le nombre total de comptes) si une méthode gRPC dédiée existe.

---
