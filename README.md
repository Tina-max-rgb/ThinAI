# ThinAi — assistant personnel intelligent

ThinAi est une application Android Java pensée comme un assistant personnel de messagerie et d’appels. Elle centralise les interactions, propose des réponses contextualisées et informe son propriétaire en temps réel.

## Fonctionnalités

### Assistant de réponse intelligent
- Réponse automatique aux SMS entrants.
- Connexion à un backend IA configurable.
- Personnalité de l’assistant : ThinAi répond au nom de son propriétaire.
- Message de secours personnalisable lorsque le service IA est indisponible.
- Activation/désactivation rapide des réponses automatiques.

### Gestion des appels
- Notification prioritaire à chaque appel entrant.
- Canal de notification dédié à ThinAi.
- Base prête pour ajouter : journal d’appels, règles par contact, réponse SMS après appel manqué et résumé d’activité.

### Réglages
- URL du service IA configurable depuis l’application.
- Mode assistant activable depuis l’écran principal.
- Stockage local des préférences.
- Architecture simple et extensible : `MainActivity`, `SmsReceiver`, `CallReceiver`, `AiClient`.

## Évolution prévue
- Historique local des conversations.
- Contacts favoris et listes d’exclusion.
- Règles horaires (travail, nuit, vacances).
- Modèles de ton : professionnel, chaleureux, concis.
- Validation avant envoi et aperçu de réponse.
- Tableau de bord : messages traités, appels manqués, activité du jour.
- Notifications enrichies avec actions rapides.
- Chiffrement local des données et authentification biométrique.
- Synchronisation avec un calendrier et rappels intelligents.

## Architecture
- **Java / Android SDK**
- **BroadcastReceivers** pour les événements SMS et appels
- **AiClient** pour l’intégration HTTP avec le service IA
- **SharedPreferences** pour les réglages locaux
- **Notifications Android** pour les alertes d’appel

## Installation
1. Ouvrir le projet dans Android Studio.
2. Lancer l’application sur un appareil Android.
3. Saisir l’URL de votre backend IA.
4. Activer les réponses automatiques depuis l’écran principal.

## Contrat du backend IA
ThinAi envoie une requête `POST` JSON :

```json
{
  "assistant": "ThinAi",
  "from": "+33123456789",
  "message": "Bonjour, êtes-vous disponible ?"
}
```

Le backend retourne une réponse texte courte, prête à être envoyée.

## Structure
```text
app/
 └── src/main/java/com/thinai/assistant/
     ├── MainActivity.java
     ├── AiClient.java
     ├── SmsReceiver.java
     └── CallReceiver.java
```
