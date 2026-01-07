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

#### Language Toggle Button
Located in the Home Screen toolbar:
- Shows "Ar" when current language is English → Click to switch to Arabic
- Shows "En" when current language is Arabic → Click to switch to English

#### Supported String Resources

**English (`values/strings.xml`):**
```xml
<string name="app_name">User Management Demo</string>
<string name="add">Add</string>
<string name="no_data_found">No data found</string>
<string name="name">Name</string>
<string name="age">Age</string>
<string name="job_title">Job Title</string>
<string name="gender">Gender</string>
<string name="male">Male</string>
<string name="female">Female</string>
<string name="change_language">Change Language</string>
<string name="arabic">Ar</string>
<string name="english">En</string>
```

**Arabic (`values-ar/strings.xml`):**
```xml
<string name="app_name">إدارة المستخدمين</string>
<string name="add">إضافة</string>
<string name="no_data_found">لا توجد بيانات</string>
<string name="name">الاسم</string>
<string name="age">العمر</string>
<string name="job_title">المسمى الوظيفي</string>
<string name="gender">الجنس</string>
<string name="male">ذكر</string>
<string name="female">أنثى</string>
<string name="change_language">تغيير اللغة</string>
<string name="arabic">العربية</string>
<string name="english">الإنجليزية</string>
```

---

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

## 🗄️ Database Schema

### Room Database (Version 2)

The app uses Room Database with two tables:

#### 1. Persons Table
```sql
CREATE TABLE persons (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    age INTEGER NOT NULL,
    jobTitle TEXT NOT NULL,
    gender TEXT NOT NULL
)
```

#### 2. Settings Table (Language Persistence)
```sql
CREATE TABLE settings (
    id INTEGER PRIMARY KEY NOT NULL,
    languageCode TEXT NOT NULL DEFAULT 'en'
)
```

#### Database Migration (v1 → v2)
```kotlin
private val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(database: SupportSQLiteDatabase) {
        database.execSQL(
            "CREATE TABLE IF NOT EXISTS settings (id INTEGER PRIMARY KEY NOT NULL, languageCode TEXT NOT NULL DEFAULT 'en')"
        )
    }
}
```

---

## 🌐 Language Management System

### LanguageManager Class
Handles all language-related operations:

```kotlin
@Singleton
class LanguageManager @Inject constructor(
    private val settingsDao: SettingsDao
) {
    // Get current language as Flow (reactive)
    fun getCurrentLanguage(): Flow<String>
    
    // Get language code synchronously
    suspend fun getLanguageCodeSync(): String
    
    // Set and apply language (saves to DB + applies to UI)
    suspend fun setLanguage(context: Context, languageCode: String)
    
    // Apply language using LocaleManager (Android 13+) or AppCompatDelegate
    fun applyLanguage(context: Context, languageCode: String)
    
    // Check if language is Arabic
    fun isArabic(languageCode: String): Boolean
    
    // Toggle between Arabic and English
    fun toggleLanguage(currentLanguage: String): String
}
```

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

## 📦 Dependencies

```kotlin
// Room Database
implementation(libs.room.runtime)
implementation(libs.room.ktx)
ksp(libs.room.compiler)

// Navigation
implementation(libs.navigation.compose)

// Hilt Dependency Injection
implementation(libs.hilt.android)
ksp(libs.hilt.compiler)
implementation(libs.hilt.navigation.compose)

// Lifecycle & ViewModel
implementation(libs.lifecycle.viewmodel.compose)
implementation(libs.lifecycle.runtime.compose)

// AppCompat (for locale support)
implementation(libs.appcompat)
```

---

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or newer
- JDK 17+
- Android SDK 24+ (minSdk)

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/UserManagementDemo.git
   ```

2. **Open in Android Studio**
   - File → Open → Select project folder

3. **Sync Gradle files**
   - Click "Sync Now" when prompted

4. **Run the app**
   - Select device/emulator
   - Click Run (▶️)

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

---

## ✨ Key Features Implementation

### 1. Language Toggle in Toolbar
```kotlin
TopAppBar(
    title = { Text(stringResource(R.string.user_management_demo)) },
    actions = {
        TextButton(onClick = { viewModel.toggleLanguage(context) }) {
            Text(
                text = if (currentLanguage == "ar")
                    stringResource(R.string.english)
                else
                    stringResource(R.string.arabic)
            )
        }
    }
)
```

### 2. Language Persistence with Room
```kotlin
@Entity(tableName = "settings")
data class SettingsEntity(
    @PrimaryKey
    val id: Int = 1,
    val languageCode: String = "en"
)

@Dao
interface SettingsDao {
    @Query("SELECT * FROM settings WHERE id = 1")
    fun getSettings(): Flow<SettingsEntity?>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveSettings(settings: SettingsEntity)
}
```

### 3. StateFlow for Reactive State Management
```kotlin
private val _state = MutableStateFlow(HomeState())
val state: StateFlow<HomeState> = _state.asStateFlow()

val currentLanguage: StateFlow<String> = languageManager.getCurrentLanguage()
    .stateIn(viewModelScope, SharingStarted.Eagerly, "en")
```

### 4. No App Restart Required
The language change is applied using `AppCompatDelegate`:
```kotlin
fun applyLanguage(context: Context, languageCode: String) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        context.getSystemService(LocaleManager::class.java)
            .applicationLocales = LocaleList.forLanguageTags(languageCode)
    } else {
        AppCompatDelegate.setApplicationLocales(
            LocaleListCompat.forLanguageTags(languageCode)
        )
    }
}
```

---

## 🧪 Testing

```bash
# Run unit tests
./gradlew test

# Run instrumented tests
./gradlew connectedAndroidTest
```

---

## 📝 License

This project is open source and available under the **MIT License**.

```
MIT License

Copyright (c) 2026

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

---

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

1. Fork the project
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

## 📧 Contact

For any questions or suggestions, please open an issue in this repository.

---

<p align="center">
  Made with ❤️ using Kotlin & Jetpack Compose
</p>
