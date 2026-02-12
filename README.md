## Shangri-La Petition Platform

Shangri-La Petition Platform is an Android application that digitizes the public petition process for the fictional state of Shangri-La. It allows **citizens (petitioners)** to register, log in, create petitions, and track them, while **committee members** can review petitions, monitor signatures, and write responses once petitions reach a defined signature threshold.

### Features

- **Role-based access**
  - Petitioner login and sign-up flows.
  - Committee member login and dashboard.
- **Petition management**
  - Create new petitions with details such as title, description, and date.
  - Store and retrieve petitions using a local SQLite database.
  - Display a list of existing petitions for review.
- **Committee dashboard**
  - View all submitted petitions in a scrollable list.
  - Configure a **signature threshold** for when a petition should be considered for response.
  - Open a dialog to **write and submit a response** for qualifying petitions.
- **Simple Android UI**
  - Activity-based navigation between login, sign-up, dashboards, and petition screens.
  - Uses Material components and constraint layouts for a clean and responsive interface.

### Tech Stack

- **Platform**: Android (mobile)
- **Language**: Java
- **Minimum SDK**: 24
- **Build system**: Gradle (Kotlin DSL)
- **Database**: SQLite via custom helper classes (`DatabaseHelper`, `DatabasePetition`)

### Project Structure (high level)

- `app/src/main/java/com/example/shangri_lapetitionplatform/`
  - `MainActivity` – entry point with navigation to petitioner/committee flows.
  - `PetitionerLoginActivity` / `PetitionerSignUpActivity` – petitioner authentication and registration.
  - `PetitionDashboardActivity` – petitioner view to see petitions (and potentially interact with them).
  - `CreatePetitionActivity` – screen for petitioners to create new petitions.
  - `CommitteeLoginActivity` / `CommitteeDashboardActivity` – committee authentication and petition review.
  - `DatabaseHelper`, `DatabasePetition` – SQLite database helpers for users and petitions.
- `app/src/main/res/layout/` – XML layout files for all activities.
- `app/src/main/res/values/` – strings, colors, themes, and IDs.

### How to Run the Project

1. **Prerequisites**
   - Android Studio (Giraffe or newer recommended).
   - Android SDK with **API 34** installed.

2. **Steps**
   - Clone the repository:
     ```bash
     git clone https://github.com/shivangikpatel17/Shangri-La-Petition-Platform.git
     ```
   - Open the project in **Android Studio**.
   - Let Gradle sync finish.
   - Connect an Android device or start an emulator.
   - Click **Run ▶** to build and install the app.

### Possible Improvements

- Persist committee responses in the database and show them to petitioners.
- Add input validation and better error handling across all forms.
- Implement search/filter for petitions in both petitioner and committee dashboards.
- Add unit tests and UI tests for critical flows (login, petition creation, threshold checks).

