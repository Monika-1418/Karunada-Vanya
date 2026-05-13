# Karunada-Vanya

**Wildlife Education & Alert App**

Karunada-Vanya is an Android application designed for wildlife education and community safety. It adapts its interface based on the user's age to provide the most relevant experience.

## Features
- **Age-Based Personalization:** 
    - **Children (≤16):** Focuses on Wildlife Wiki, Quizzes, and Forest Sounds.
    - **Adults (>16):** Focuses on Live Alerts and Safety Guides.
- **Secure Authentication:** Firebase Email/Password login.
- **Activity History:** Tracks viewed animals, quiz scores, and alerts.
- **Offline Support:** Local caching using Room Database.
- **Real-time Sync:** Powered by Firebase Realtime Database.

## Setup
1. Clone the repository.
2. Add your own `google-services.json` to the `app/` directory from the Firebase Console.
3. Sync Gradle and run the project.

## Tech Stack
- Kotlin
- Jetpack Compose
- Firebase (Auth & Realtime Database)
- Room Database
- MVVM Architecture
