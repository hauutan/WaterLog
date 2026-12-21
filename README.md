# WaterLog
WaterLog is a simple Android App hydration/water-intake tracking app built with Kotlin on Android Studio using Compose

**Architecture & Key Components**

1. Data Layer (data/): \
WaterEntry.kt — Entity/model representing a logged water-intake record. \
WaterDao.kt — Data access operations (queries/inserts/updates/deletes). \
WaterDatabase.kt — Local database setup (e.g., Room) hosting WaterDao. \
\
2. State & Navigation (ui/): \
WaterViewModel.kt — Exposes UI state and coordinates actions between screens and the data layer.\
navigation/WaterApp.kt — Top-level navigation graph connecting screens.\
screens/HomeScreen.kt — Primary intake overview/dashboard.\
screens/AddWaterScreen.kt — Form/controls for logging new water entries.\
screens/DetailScreen.kt — Inspection/management view for an entry or day's log.\
\
3. Theme & Resources (ui/theme/, res/): Material theme definitions (Color.kt, Theme.kt, Type.kt), adaptive launcher icons, backup/data-extraction rules (backup_rules.xml, data_extraction_rules.xml).

**Prerequisites & Setup** \
Android Studio (with Android SDK and an emulator or physical Android device configured). \
JDK compatible with Gradle 8.13 and Kotlin DSL (build.gradle.kts). \
Local SDK Path: Ensure local.properties points to your local sdk.dir (do not commit machine-specific paths to shared repos). \
