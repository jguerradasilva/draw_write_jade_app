<div align="center">

# 🎨 Draw and Write, Jade

### A creative drawing and writing app for children

[![Android](https://img.shields.io/badge/Android-26%2B-3DDC84?style=flat-square&logo=android&logoColor=white)](https://developer.android.com/)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.0-7F52FF?style=flat-square&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?style=flat-square)](https://developer.android.com/compose)

*A landscape Android notebook for freehand drawing and writing.*

[About](#-about) • [Features](#-features) • [Installation](#-installation-and-setup) • [Technology](#-technology-stack) • [Development](#-development)

</div>

---

## 📖 About

Draw and Write, Jade is an Android application designed as a simple, child-friendly digital notebook. It provides separate drawing and writing experiences, a color palette, and local persistence for saved pages.

## ✨ Features

- 🖌️ Freehand drawing canvas with touch input
- ✍️ Full-screen writing workspace
- 🌈 Selectable notebook color palette
- 💾 Local saving for drawings and text pages
- ➕ New-page flow with save or discard confirmation
- 📱 Landscape-oriented interface
- ♿ Accessibility labels for the drawing area

## 🚀 Installation and Setup

### ✅ Prerequisites

- Android Studio
- JDK 17
- Android SDK 35
- Android device or emulator running Android 8.0 (API 26) or later

### ⚙️ Initial Setup

```bash
git clone https://github.com/jguerradasilva/draw_write_jade_app.git
cd draw_write_jade_app
./gradlew assembleDebug
```

Open the project in Android Studio and run the `app` configuration on a compatible device or emulator.

On Windows:

```powershell
.gradlew.bat assembleDebug
```

## 📁 Project Structure

```text
draw_write_jade_app/
├── app/
│   └── src/main/
│       ├── java/com/cadernoinfantil/
│       │   ├── MainActivity.kt
│       │   ├── Screens.kt
│       │   ├── Models.kt
│       │   └── NotebookStorage.kt
│       └── AndroidManifest.xml
├── .github/workflows/       # APK release workflow
├── build.gradle.kts
└── settings.gradle.kts
```

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Kotlin 2.0 | Application language |
| Jetpack Compose | Native declarative UI |
| Material 3 | Interface components |
| Android SDK 35 | Build and target platform |
| Gradle Kotlin DSL | Build configuration |
| JUnit 4 | Unit testing |

## 💻 Development

```bash
./gradlew test
./gradlew assembleDebug
```

Release signing values are read from environment variables such as `KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, and `KEY_PASSWORD`. Do not commit keystores or credentials.

## 📚 Documentation and Resources

- [Android Developers](https://developer.android.com/)
- [Jetpack Compose Documentation](https://developer.android.com/compose)
- [Material 3 for Compose](https://developer.android.com/develop/ui/compose/designsystems/material3)

## 🤝 Contributing

Contributions are welcome. Please test changes on a compatible Android device or emulator and keep child-friendly usability in mind.

## 📄 License

No license has been specified yet. All rights are reserved unless the repository owner adds a license file.

## 👤 Author

**Developed by:** [@jguerradasilva](https://github.com/jguerradasilva)

- LinkedIn: [jguerradasilva](https://www.linkedin.com/in/jguerradasilva/)
- GitHub: [@jguerradasilva](https://github.com/jguerradasilva)

## 📊 Project Status

![Status](https://img.shields.io/badge/Status-Active-success?style=flat-square)
![Platform](https://img.shields.io/badge/Platform-Android-3DDC84?style=flat-square)

<div align="center">

### ⭐ If this project was useful, consider giving it a star!

**Version:** 1.0.0 | **Last Update:** December 2026

</div>