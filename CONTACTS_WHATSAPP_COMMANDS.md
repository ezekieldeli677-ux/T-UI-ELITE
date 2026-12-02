# Commandes T-UI ELITE — contacts

Les commandes natives historiques sont conservées. La commande `cntcts` reçoit des sous-commandes supplémentaires :

- `cntcts -ls` : liste les contacts avec leurs numéros.
- `cntcts -add` : ouvre le formulaire Android d'ajout.
- `cntcts -edit <numéro>` : ouvre la fiche Android en édition.
- `cntcts -rm <numéro>` : supprime le contact associé au numéro (permission d'écriture requise).
- `cntcts -l <numéro>` : affiche les informations du contact.
- `cntcts -search <nom-ou-numéro>` : filtre les contacts locaux.
- `cntcts -call <numéro>` : ouvre le composeur téléphonique sans lancer l'appel automatiquement.
- `cntcts -sms <numéro>` : ouvre l'application SMS pour ce numéro.

Les permissions Android de lecture/écriture des contacts restent soumises au consentement du système. L'appel utilise le composeur et le SMS ouvre l'application de messagerie : T-UI ELITE ne contourne pas les confirmations Android.
