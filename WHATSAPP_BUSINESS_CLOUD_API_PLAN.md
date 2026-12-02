# T-UI ELITE — intégration WhatsApp Business Cloud API

## Décision d'architecture

Le client Android T-UI ELITE ne doit pas contenir de jeton permanent Meta ni appeler directement l'API Graph avec un secret embarqué dans l'APK. Un APK peut être décompilé : les identifiants seraient exposés.

L'intégration de production utilise donc un service HTTPS intermédiaire contrôlé par le propriétaire de l'entreprise :

`T-UI ELITE (Android) <-> API HTTPS privée <-> Meta WhatsApp Cloud API`

Les messages entrants suivent le chemin inverse via un webhook HTTPS Meta vers le service, puis sont récupérés par T-UI ELITE.

## Fonctions prévues dans l'interface T-UI ELITE

- État de connexion du compte WhatsApp Business.
- Liste paginée des conversations et recherche.
- Consultation de l'historique d'une conversation.
- Réponse texte et envoi de médias.
- Réception des nouveaux messages et statuts de livraison via synchronisation/polling ou notifications push.
- Modèles approuvés, statut et sélection de langue.
- Gestion des contacts clients et association avec les contacts Android.

## Contrat HTTPS proposé pour le backend

Toutes les routes sont sous `/v1/whatsapp` et exigent une authentification utilisateur côté serveur.

- `GET /status` — état de la connexion, numéro professionnel et permissions disponibles.
- `GET /conversations?cursor=...` — conversations paginées.
- `GET /conversations/{id}/messages?cursor=...` — messages paginés.
- `POST /messages` — envoi `{ "to": "...", "type": "text", "text": "..." }` ou payload de modèle/média.
- `GET /templates` — modèles approuvés.
- `POST /webhook/meta` — réception des événements Meta; vérification du challenge et de la signature avant traitement.

Le backend doit gérer les jetons Meta, leur renouvellement, les permissions `whatsapp_business_messaging` et `whatsapp_business_management`, l'ID du compte WhatsApp Business, le Phone Number ID, la validation du webhook, la déduplication des événements, les reprises et la journalisation sans exposer les secrets.

## Règles WhatsApp à respecter

- Les messages initiés par l'entreprise hors de la fenêtre de service client doivent utiliser un modèle approuvé selon les règles Meta en vigueur.
- Le consentement/opt-in du destinataire et les demandes de désinscription doivent être respectés.
- Ne pas importer les messages privés de l'application WhatsApp Business par lecture de base de données ou accessibilité non autorisée.
- L'accès Cloud API suppose un portefeuille professionnel Meta, un compte WhatsApp Business et un numéro configuré/validé. Les étapes exactes dépendent du parcours d'inscription Meta.

## Sécurité et confidentialité

- Aucun jeton Meta permanent dans le code source, les préférences Android, les logs ou l'APK.
- HTTPS obligatoire; authentification du backend distincte de l'identité Meta.
- Stockage minimal des conversations, chiffrement au repos côté serveur, contrôle d'accès et suppression/export des données selon la politique de l'entreprise.
- Demander explicitement les permissions Android Contacts seulement au moment où l'utilisateur utilise la fonction concernée.

## État

Le présent document prépare le contrat et les exigences. Il ne constitue pas une connexion WhatsApp active : aucun backend, compte Meta, webhook, identifiant de numéro ni jeton n'a été fourni ou configuré. Les écrans et appels réseau WhatsApp ne sont pas déclarés opérationnels tant que le backend n'est pas développé, déployé et testé.
