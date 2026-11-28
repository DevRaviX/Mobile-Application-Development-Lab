<div align="center">

# 📱 Mobile Application Development Lab (`MCA-331`)

**Standalone Android Studio Jetpack Compose Projects & Complete Practical Lab Manual**

[![Kotlin](https://img.shields.io/badge/Kotlin-2.2%20%2F%202.4-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)](https://developer.android.com/jetpack/compose)
[![Room SQLite](https://img.shields.io/badge/Room%20SQLite-2.8.5%20%2B%20KSP-0F9D58?style=for-the-badge&logo=sqlite&logoColor=white)](https://developer.android.com/training/data-storage/room)
[![Navigation Compose](https://img.shields.io/badge/Navigation%20Compose-Type--Safe%202.10-00897B?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com/guide/navigation)
[![NIT Kurukshetra](https://img.shields.io/badge/NIT%20Kurukshetra-MCA%20Sem%20V-1B365D?style=for-the-badge)](https://nitkkr.ac.in/)

📄 **[Download Complete Lab Manual (PDF)](./MD_Lab_Manual_Ravi_Kant_Gupta.pdf)** &nbsp;|&nbsp; 📝 **[Download Complete Lab Manual (DOCX)](./MD_Lab_Manual_Ravi_Kant_Gupta.docx)** &nbsp;|&nbsp; 📦 **[Download Signed Release APKs](https://github.com/DevRaviX/Mobile-Application-Development-Lab/releases)**

</div>

---

## 🎓 Course & Submission Details

| Field | Details |
| :--- | :--- |
| **Student Name** | **Ravi Kant Gupta** |
| **Roll Number** | `524410027` |
| **Group** | `G3` |
| **Course & Semester** | Master of Computer Applications (MCA) — **Semester V** |
| **University** | **National Institute of Technology (NIT), Kurukshetra** |
| **Subject & Code** | Mobile Application Development Lab (**MCA-331**) |
| **Submitted To** | **Dr. Munish Bhatia** |
| **Academic Session** | **2026–2027** |

---

## 📚 Practicals Index

Each practical is organized as a **self-contained, standalone Android Studio project** (`Practical_1/` through `Practical_5/`) built with Gradle Kotlin DSL (`build.gradle.kts`), Material Design 3, and verified on an Android Virtual Device (**Pixel 8 — API 35, `arm64-v8a`**).

| No. | Program Title | Project Folder | Package | Key Technologies |
| :---: | :--- | :---: | :--- | :--- |
| **01** | **Environment Setup, Project Anatomy & Personalized Greeting App** | [`Practical_1/`](./Practical_1/) | `com.ravi.practical1` | Android Studio, AVD, `AndroidManifest.xml`, `safeDrawingPadding()`, `BackHandler`, Kotlin Tour |
| **02** | **Restaurant Data Entry Form with Jetpack Compose** | [`Practical_2/`](./Practical_2/) | `com.ravi.practical2` | `Column`, `Row`, `FlowRow`, `OutlinedTextField`, `RadioButton`, `FilterChip`, Validation, `SnapshotStateList` |
| **03** | **Production-Level Type-Safe Navigation in Jetpack Compose** | [`Practical_3/`](./Practical_3/) | `com.ravi.practical3` | Navigation Compose `2.10.2`, Kotlinx Serialization `1.9.0`, `@Serializable` Routes, `toRoute<T>()`, `popUpTo` |
| **04** | **Local Storage using SQLite Room & APK Generation** | [`Practical_4/`](./Practical_4/) | `com.ravi.practical4` | Room `2.8.5`, KSP `2.3.10`, `@Entity`, `@Dao`, `@Database`, `Flow`/`StateFlow`, Debug & Signed Release APK |
| **05** | **Restaurant Table Management App (`DineDesk`)** | [`Practical_5/`](./Practical_5/) | `com.ravi.practical5` | 4-Table Relational Room DB, MVVM Repository, Material 3 `NavigationBar`, Type-Safe Nav, Custom Icon, `<200` LOC/file |

---

## 🖥️ Program Showcase & Verified Emulator Outputs

### 1️⃣ Practical 1 — Environment Setup, Project Anatomy & Personalized Greeting App
> **Project:** [`Practical_1/`](./Practical_1/) &nbsp;|&nbsp; **Entry Point:** [`MainActivity.kt`](./Practical_1/app/src/main/java/com/ravi/practical1/MainActivity.kt)

Explores the Android Studio project structure, `AndroidManifest.xml` launcher activity contract, Gradle Kotlin DSL configuration, and edge-to-edge Jetpack Compose UI featuring a practicals dashboard menu, personalized student greeting card, and interactive Project Anatomy & Kotlin summary screen.

<table>
  <tr>
    <td align="center"><img src="./screenshots/p1_menu.png" width="240" alt="Practicals Dashboard Menu" /><br/><b>Dashboard Menu</b></td>
    <td align="center"><img src="./screenshots/p1_greeting.png" width="240" alt="Personalized Greeting Card" /><br/><b>Personalized Greeting</b></td>
    <td align="center"><img src="./screenshots/p1_anatomy.png" width="240" alt="Project Anatomy & Kotlin Summary" /><br/><b>Project Anatomy &amp; Kotlin</b></td>
  </tr>
</table>

---

### 2️⃣ Practical 2 — Restaurant Data Entry Form with Jetpack Compose
> **Project:** [`Practical_2/`](./Practical_2/) &nbsp;|&nbsp; **Screen:** [`RestaurantFormScreen.kt`](./Practical_2/app/src/main/java/com/ravi/practical2/ui/RestaurantFormScreen.kt)

Implements a multi-section Restaurant Registration form using `ElevatedCard`, `OutlinedTextField` (with floating labels, icons, keyboard actions, and inline error state), an accessible mutually exclusive `RestaurantRadioGroup`, `FilterChip` amenities in `FlowRow`, JUnit-tested form validation ([`RestaurantFormState.kt`](./Practical_2/app/src/main/java/com/ravi/practical2/model/RestaurantFormState.kt)), and a live reactive `mutableStateListOf<Restaurant>()` ledger with delete support.

<table>
  <tr>
    <td align="center"><img src="./screenshots/p2_form.png" width="260" alt="Restaurant Registration Form" /><br/><b>Form Inputs &amp; RadioGroup</b></td>
    <td align="center"><img src="./screenshots/p2_ledger.png" width="260" alt="Registered Establishments Ledger" /><br/><b>Amenities, Toast &amp; Live Ledger</b></td>
  </tr>
</table>

---

### 3️⃣ Practical 3 — Production-Level Type-Safe Navigation in Jetpack Compose
> **Project:** [`Practical_3/`](./Practical_3/) &nbsp;|&nbsp; **Routes & Graph:** [`NavRoutes.kt`](./Practical_3/app/src/main/java/com/ravi/practical3/navigation/NavRoutes.kt) · [`NavGraph.kt`](./Practical_3/app/src/main/java/com/ravi/practical3/navigation/NavGraph.kt)

Replaces fragile string routes with compile-time type-safe `@Serializable sealed class` routes powered by **Navigation Compose 2.10.2** and **Kotlinx Serialization 1.9.0**. Screens are decoupled via callback state hoisting and support input validation, single-argument (`Welcome(userName)`) and multi-argument (`Profile(userId, email, isVerified)`) `toRoute<T>()` deserialization, and back-stack cleanup via `popUpTo(inclusive = true)`.

<table>
  <tr>
    <td align="center"><img src="./screenshots/p3_login.png" width="200" alt="Login Screen" /><br/><b>Login (Validated)</b></td>
    <td align="center"><img src="./screenshots/p3_welcome.png" width="200" alt="Welcome Screen" /><br/><b>Welcome (Typed Arg)</b></td>
    <td align="center"><img src="./screenshots/p3_home.png" width="200" alt="Home Screen" /><br/><b>Home Dashboard</b></td>
    <td align="center"><img src="./screenshots/p3_profile.png" width="200" alt="Profile Screen" /><br/><b>Multi-Arg Profile</b></td>
  </tr>
</table>

---

### 4️⃣ Practical 4 — Local Storage with SQLite Room & APK Generation
> **Project:** [`Practical_4/`](./Practical_4/) &nbsp;|&nbsp; **Modules:** [`room/`](./Practical_4/app/src/main/java/com/ravi/practical4/room/) · [`passbook/`](./Practical_4/app/src/main/java/com/ravi/practical4/passbook/)

Demonstrates persistent offline storage using **Room 2.8.5** with **KSP 2.3.10**, Kotlin Coroutines `Flow`, `ViewModel` (`StateFlow` via `stateIn`), and `collectAsState()`. Combines both the **Paytm Passbook** ledger (computing real-time `CREDIT` / `DEBIT` / `Available Balance` via SQLite `SUM` queries with category filter chips) and the **Users Room CRUD Demo** inside a Material 3 `NavigationBar`, alongside both **Debug** and **R8-minified Signed Release APK** generation.

<table>
  <tr>
    <td align="center"><img src="./screenshots/p4_passbook.png" width="240" alt="Paytm Passbook Overview" /><br/><b>Passbook Balance &amp; Entry</b></td>
    <td align="center"><img src="./screenshots/p4_passbook_history.png" width="240" alt="Paytm Passbook SQLite History" /><br/><b>Transaction History &amp; Filters</b></td>
    <td align="center"><img src="./screenshots/p4_users_room.png" width="240" alt="Users Room Demo" /><br/><b>Users Room CRUD Tab</b></td>
  </tr>
</table>

---

### 5️⃣ Practical 5 — Restaurant Table Management App (`DineDesk`)
> **Project:** [`Practical_5/`](./Practical_5/) &nbsp;|&nbsp; **Architecture:** Clean MVVM + Relational Room SQLite + Type-Safe Navigation

Built from scratch to fulfill the capstone specification: an offline **Restaurant Table Management App** with a 4-entity relational Room database (foreign keys & cascading deletes), state-preserving Material 3 Bottom Navigation (`Tables` ↔ `Menu`), Type-Safe `OrderRoute(tableId)` routing, live `+`/`-` quantity billing, one-tap table checkout, modular source files (every Kotlin file `< 175` lines), a custom vector adaptive launcher icon ([`ic_launcher_foreground.xml`](./Practical_5/app/src/main/res/drawable/ic_launcher_foreground.xml)), and R8-optimized signed release APK output.

```mermaid
flowchart LR
    UI["Compose UI (Tables, Menu, Order)"] -->|Events| VM["ViewModels (StateFlow)"]
    VM -->|Calls| Repo["RestaurantRepository"]
    Repo -->|Flow & Suspend| DB["Room Database (RestaurantDatabase)"]
    DB --> T1["restaurant_tables"]
    DB --> T2["menu_items"]
    DB --> T3["orders (FK: tableId)"]
    DB --> T4["order_items (FK: orderId, menuItemId)"]
```

<table>
  <tr>
    <td align="center"><img src="./screenshots/p5_tables_initial.png" width="200" alt="Tables Floor Plan Initial" /><br/><b>Floor Plan (Available)</b></td>
    <td align="center"><img src="./screenshots/p5_menu.png" width="200" alt="Categorized Menu" /><br/><b>Categorized Menu</b></td>
    <td align="center"><img src="./screenshots/p5_order.png" width="200" alt="Table Order & Live Bill" /><br/><b>Live Table Order &amp; Bill</b></td>
    <td align="center"><img src="./screenshots/p5_tables_occupied.png" width="200" alt="Floor Plan Occupied" /><br/><b>Updated Occupied Table</b></td>
  </tr>
</table>

---

## 🗂️ Repository Structure

```text
Mobile-Application-Development-Lab/
├── MD_Lab_Manual_Ravi_Kant_Gupta.pdf    # Compiled 99-page academic lab manual (XeLaTeX)
├── MD_Lab_Manual_Ravi_Kant_Gupta.docx   # Editable Microsoft Word lab manual
├── Practical_1/                         # Standalone Project 1: Environment Setup & Greeting
├── Practical_2/                         # Standalone Project 2: Restaurant Data Entry Form
├── Practical_3/                         # Standalone Project 3: Type-Safe Navigation Compose
├── Practical_4/                         # Standalone Project 4: SQLite Room & Paytm Passbook
├── Practical_5/                         # Standalone Project 5: DineDesk Table Management App
├── screenshots/                         # Verified Pixel 8 API 35 emulator screenshots
├── .gitignore
└── README.md
```

---

## ⚙️ Build & Run Instructions

### Prerequisites
- **Android Studio** (or Gradle CLI with **JDK 25**)
- **Android SDK:** Compile SDK `37`, Target SDK `37`, Minimum SDK `33`
- **Emulator / Physical Device:** Android 13+ (API 33+)

### Running Any Practical via Gradle CLI

```bash
# Clone the repository
git clone https://github.com/DevRaviX/Mobile-Application-Development-Lab.git
cd Mobile-Application-Development-Lab

# Build debug APK & run unit tests for any practical (replace Practical_5 with Practical_1..5)
cd Practical_5
echo "sdk.dir=$HOME/Library/Android/sdk" > local.properties   # adjust to your Android SDK path
./gradlew assembleDebug testDebugUnitTest
```

### Generating Signed Release APKs (`Practical_4` & `Practical_5`)

Signing keystores are excluded from version control via `.gitignore`. To build a signed `app-release.apk` locally for Practical 4 or 5:

```bash
cd Practical_5
mkdir -p keystore
keytool -genkeypair -v -keystore keystore/practical5-release.jks \
  -keyalg RSA -keysize 2048 -validity 10000 -alias practical5_key \
  -storepass password123 -keypass password123 \
  -dname "CN=Ravi Kant Gupta, OU=MCA, O=NIT Kurukshetra, L=Kurukshetra, ST=Haryana, C=IN"

./gradlew assembleRelease
# Output: app/build/outputs/apk/release/app-release.apk
```

*(For Practical 4, use `keystore/practical4-release.jks` and alias `practical4_key` — or download prebuilt signed APKs from the [GitHub Releases](https://github.com/DevRaviX/Mobile-Application-Development-Lab/releases) page.)*

---

## 🛠️ Tech Stack & Verification

- **Language & Declarative UI:** Kotlin (`2.2.10` / `2.4.21`), Jetpack Compose, Material Design 3
- **Navigation:** `androidx.navigation:navigation-compose:2.10.2`, `kotlinx-serialization-json:1.9.0`
- **Persistence:** `androidx.room` (`2.8.5`) with KSP (`2.3.10`), Kotlin Coroutines `Flow`, `StateFlow`
- **Testing & Verification:** Every project builds cleanly (`assembleDebug` / `assembleRelease`), passes JUnit unit tests (`testDebugUnitTest`), and was verified interactively on a `Pixel 8 API 35` emulator.
- **Course Reference:** Inspired by [`scyther/mobileDevelopmentLab`](https://github.com/scyther/mobileDevelopmentLab).
