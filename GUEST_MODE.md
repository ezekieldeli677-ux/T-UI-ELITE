# Mode invité – T-UI ELITE

À la première activation du mode invité, l'utilisateur doit sélectionner **exactement quatre applications** dans la liste des applications installées. Le choix est conservé dans les préférences locales de T-UI ELITE.

Pendant la session invité :
- les lancements d'applications depuis le launcher sont autorisés uniquement si leur package figure dans la liste des quatre applications ;
- le lancement direct via `apps -frc` applique la même vérification ;
- l'exécution de commandes via le pont Termux est désactivée.

Pour changer les quatre applications mémorisées, effacer les données de T-UI ELITE ou réinitialiser les préférences locales de l'application, puis entrer à nouveau en mode invité.

## Limite de sécurité
Cette fonction ne constitue pas un kiosque Android. Elle contrôle les voies de lancement prises en charge par T-UI ELITE, mais ne bloque pas le bouton Accueil, les réglages Android, les notifications, ni le lancement d'applications depuis un autre launcher. Pour une restriction système complète, il faut configurer T-UI ELITE comme application propriétaire de l'appareil (Device Owner) et activer le mode Lock Task, avec une procédure d'administration Android adaptée.
