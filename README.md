# 🧑‍💼 User Management Demo

A modern Android application for user management built with **MVVM Clean Architecture**, featuring **multi-language support (Arabic/English)** with RTL layout support and **persistent language preferences** using Room Database.

<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-1.9+-blue.svg" alt="Kotlin Version" />
  <img src="https://img.shields.io/badge/Jetpack%20Compose-Material3-green.svg" alt="Jetpack Compose" />
  <img src="https://img.shields.io/badge/Architecture-MVVM%20Clean-orange.svg" alt="Architecture" />
  <img src="https://img.shields.io/badge/License-MIT-yellow.svg" alt="License" />
</p>

---

## 📱 Features

### Core Features
- **Home Screen**: Displays a list of persons with their details
  - Shows "No data found" message when the list is empty (لا توجد بيانات)
  - Floating Action Button to add new entries
  - Real-time data updates with StateFlow
  
- **Add Screen**: Form to add a new person
  - Name field
  - Age dropdown (18-50)
  - Job Title field
  - Gender selection (Male/Female - ذكر/أنثى)
  - Toolbar with back navigation

### 🌍 Multi-Language Support (Localization)

This app supports **Arabic (RTL)** and **English (LTR)** languages with the following features:

| Feature | Description |
|---------|-------------|
| **Dynamic Language Switching** | Toggle between Arabic and English directly from the toolbar without app restart |
| **RTL/LTR Support** | Automatic layout direction adjustment based on selected language |
| **Persistent Language Preference** | Language settings saved in Room Database and restored on app launch |
| **Localized Strings** | All UI text properly translated using `strings.xml` resource files |


## 🏗️ Architecture

This project follows **MVVM Clean Architecture** with the following package structure:

```
com.usermanagementdemo/
├── data/                              # Data Layer
│   ├── local/
│   │   ├── dao/
│   │   │   ├── PersonDao.kt           # Room DAO for Person
│   │   │   └── SettingsDao.kt         # Room DAO for Settings (Language)
│   │   ├── database/
│   │   │   └── AppDatabase.kt         # Room Database (v2 with migration)
│   │   ├── entity/
│   │   │   ├── PersonEntity.kt        # Person Room Entity
│   │   │   └── SettingsEntity.kt      # Settings Room Entity (Language)
│   │   └── LanguageManager.kt         # Language management utilities
│   └── repository/
│       └── PersonRepositoryImpl.kt    # Repository implementation
│
├── domain/                            # Domain Layer
│   ├── model/
│   │   └── Person.kt                  # Domain model
│   ├── repository/
│   │   └── PersonRepository.kt        # Repository interface
│   └── usecase/
│       ├── AddPersonUseCase.kt        # Add person use case
│       └── GetAllPersonsUseCase.kt    # Get all persons use case
│
├── presentation/                      # Presentation Layer
│   ├── add/
│   │   ├── AddScreen.kt               # Add screen composable
│   │   ├── AddState.kt                # Add screen state
│   │   ├── AddViewModel.kt            # Add screen ViewModel
│   │   └── components/
│   │       ├── AgeDropdown.kt         # Age selection component
│   │       └── GenderSelection.kt     # Gender selection component
│   ├── home/
│   │   ├── HomeScreen.kt              # Home screen with language toggle
│   │   ├── HomeState.kt               # Home screen state
│   │   ├── HomeViewModel.kt           # Home ViewModel with language support
│   │   └── components/
│   │       └── PersonItem.kt          # Person list item component
│   └── navigation/
│       ├── NavGraph.kt                # Navigation graph
│       └── Screen.kt                  # Screen routes
│
├── di/                                # Dependency Injection
│   └── AppModule.kt                   # Hilt module with DB migration
│
├── ui/theme/                          # UI Theme
│   ├── Color.kt
│   ├── Theme.kt
│   └── Type.kt
│
├── res/
│   ├── values/
│   │   └── strings.xml                # English strings
│   └── values-ar/
│       └── strings.xml                # Arabic strings
│
├── MainActivity.kt                    # Main Activity
└── UserManagementApplication.kt       # Application class for Hilt
```

---

## 🌐 Language Management System


### How Language Switching Works

1. **User clicks language toggle button** in toolbar
2. **ViewModel calls** `languageManager.toggleLanguage()`
3. **LanguageManager saves** new language code to Room Database
4. **LanguageManager applies** language using:
   - `LocaleManager` (Android 13+)
   - `AppCompatDelegate.setApplicationLocales()` (older versions)
5. **UI updates automatically** without app restart
6. **On next app launch**, language is restored from database

---

## 🛠️ Tech Stack

| Technology | Purpose |
|------------|---------|
| **Kotlin** | Programming Language |
| **Jetpack Compose** | Modern declarative UI toolkit |
| **Material3** | Design system with dynamic theming |
| **Room Database** | Local persistence for data & settings |
| **StateFlow** | Reactive state management |
| **Coroutines** | Asynchronous programming |
| **Hilt** | Dependency Injection |
| **Navigation Compose** | Type-safe screen navigation |
| **ViewModel** | UI state management |
| **AppCompat** | Backward-compatible locale support |


---

## 📸 Screenshots

| Home Screen (English) | Home Screen (Arabic) | Add Screen |
|----------------------|---------------------|------------|
| User list with "En→Ar" toggle | قائمة المستخدمين مع "Ar→En" | Form to add new person |

---

## 🔄 Data Flow

```
┌─────────────────────────────────────────────────────────────────┐
│                        User Interface                           │
│                    (Jetpack Compose)                            │
└─────────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                        ViewModel                                │
│              (StateFlow + Coroutines)                           │
│                                                                 │
│  ┌─────────────────┐    ┌─────────────────┐                    │
│  │  HomeViewModel  │    │  AddViewModel   │                    │
│  │                 │    │                 │                    │
│  │ + state         │    │ + state         │                    │
│  │ + currentLang   │    │ + addPerson()   │                    │
│  │ + toggleLang()  │    │                 │                    │
│  └─────────────────┘    └─────────────────┘                    │
└─────────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                        Use Cases                                │
│                    (Domain Layer)                               │
│                                                                 │
│  ┌─────────────────────┐  ┌─────────────────────┐              │
│  │ GetAllPersonsUseCase│  │  AddPersonUseCase   │              │
│  └─────────────────────┘  └─────────────────────┘              │
└─────────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                       Repository                                │
│                    (Data Layer)                                 │
│                                                                 │
│  ┌─────────────────────┐  ┌─────────────────────┐              │
│  │ PersonRepositoryImpl│  │  LanguageManager    │              │
│  └─────────────────────┘  └─────────────────────┘              │
└─────────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                     Room Database                               │
│                                                                 │
│  ┌─────────────────┐    ┌─────────────────┐                    │
│  │   PersonDao     │    │   SettingsDao   │                    │
│  │                 │    │                 │                    │
│  │ persons table   │    │ settings table  │                    │
│  │                 │    │ (language pref) │                    │
│  └─────────────────┘    └─────────────────┘                    │
└─────────────────────────────────────────────────────────────────┘
```