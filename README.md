# Bejana Mobile Challenge App

**Bejana Mobile Challenge App** is an Android application that demonstrates fetching, displaying, and managing characters from an Rock and Morty API. Users can browse a list of characters, view their details, and mark/unmark characters as favorite. This project is built using **Kotlin**, **Jetpack Compose**, and follows **Clean Architecture** principles. 📱

---

## 📑 Table of Contents

* [Introduction](https://www.google.com/search?q=%23introduction)
* [Features](https://www.google.com/search?q=%23features)
* [Libraries](https://www.google.com/search?q=%23libraries)
* [Architecture](https://www.google.com/search?q=%23architecture)
* [Project Structure](https://www.google.com/search?q=%23project-structure)
* [Unit Testing](https://www.google.com/search?q=%23unit-testing)
* [How to Run](https://www.google.com/search?q=%23how-to-run)
* [APK Link](https://www.google.com/search?q=%23apk-link)

---

## 🚀 Features

* 🖼️ **Character List**: Display a comprehensive list of characters from the API.
* 🔍 **Detail View**: View detailed information about a specific character.
* ❤️ **Favorites**: Mark/unmark characters as favorites.
* 📂 **Favorite Screen**: Dedicated screen to manage saved characters.
* ⚠️ **Error Handling**: Graceful error handling for API and network calls.

---

## 🛠️ Libraries

* **Kotlin**: Version 1.9+
* **Jetpack Compose**: Modern UI toolkit.
* **AndroidX Lifecycle**: ViewModel & StateFlow for state management.
* **Retrofit & OkHttp**: Networking and API client.
* **Gson**: JSON serialization/deserialization.
* **Room**: Local database for persistence.
* **Coroutines**: Asynchronous programming.
* **MockK & JUnit4**: Unit testing and mocking.

---

## 🏗️ Architecture

This project follows **Clean Architecture** principles to ensure scalability, maintainability, and testability:

* **Presentation Layer**: `ViewModel` + `Jetpack Compose Screens` – handles UI logic and state.
* **Domain Layer**: `UseCases` + `Domain Models` – contains business logic independent of Android framework.
* **Data Layer**: `Repository` + `DataSources` – handles data fetching and storage (Remote API & Local Room DB).

**Data Flow:**
`Screen` ➔ `ViewModel` ➔ `UseCase` ➔ `Repository` ➔ `DataSource` 🔄

---

## 📂 Project Structure

```text
app/
├─ src/main/java/com/example/takehomechallenge/
│  ├─ data/                  # Data Management Layer
│  │  ├─ local/              # Room Database, DAO, Entities
│  │  ├─ remote/             # API Services, Retrofit Client
│  │  └─ repository/         # Repository implementations connecting domain & data sources
│  │
│  ├─ di/                    # Dependency Injection modules (Hilt/Koin)
│  │
│  ├─ domain/                # Business Logic Layer
│  │  ├─ model/              # Domain Models / Entities
│  │  ├─ usecase/            # UseCase implementations (business rules)
│  │  └─ repository/         # Repository interfaces
│  │
│  ├─ presentation/          # UI Layer
│  │  ├─ common/             # Shared UI components, themes, utilities
│  │  ├─ detail/             # Detail Screen & Favorite/Other ViewModels
│  │  ├─ favorite/           # Favorite Screen & FavoriteViewModel
│  │  ├─ home/               # Home Screen & ViewModel
│  │  └─ search/             # Search Screen & ViewModel
│  │
│  ├─ MainActivity.kt        # Entry point & Navigation Host
│  └─ NavDestination.kt      # Navigation definitions
│
└─ src/test/java/             # Unit Tests for ViewModels, UseCases, etc.


```

---

## 🧪 Unit Testing

Testing is performed using **MockK** and **kotlinx-coroutines-test** to ensure reliability.

* **FavoriteViewModelTest**: Validates loading, success, and failure states of favorite characters.
* **SearchViewModelTest**: Ensures search functionality works correctly and updates UI state as expected.
* **SearchCharactersUseCaseTest**: Ensures search logic in domain layer functions correctly.

### Example Test Case for FavoriteViewModel:

```kotlin
@Test
fun `loadFavorites updates uiState with characters on success`() = runTest {
    val favoriteList = listOf(
        Character(1, "Rick", CharacterStatus.ALIVE, "Human", "Male", "Earth", "Earth", "")
    )
    coEvery { getFavoriteCharactersUseCase() } returns Result.success(favoriteList)
    
    viewModel.loadFavorites()
    testDispatcher.scheduler.advanceUntilIdle()
    
    val uiState = viewModel.uiState.first()
    Assert.assertEquals(favoriteList, uiState.favorites)
}

```

---

## 🏃 How to Run

1. **Clone the repository:**
```bash
git clone https://github.com/muktiabdii/bejana-intern-mobile-challenge

```


2. Open the project in **Android Studio**.
3. Sync project with **Gradle Files**.
4. Run on an **Emulator** or **Physical Device** (API 24+ recommended). ✅

---

## 📦 APK Link

You can download the latest version of the app here:
👉 [Download APK](https://drive.google.com/file/d/1VePgV1xPzHdwU5u-CkaCAeuV3D9oPQLr/view?usp=drive_link) 📥

---

## 👤 Author

**Mukti Abdi Syukur**
*Mobile Developer Candidate* 👨‍💻
