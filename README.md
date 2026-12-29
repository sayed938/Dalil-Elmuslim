# 📖 Dalil El Muslim | دليل المسلم

\<div align="center">

### Your Islamic Companion, All in One Place

A modern Android application that brings essential Islamic content together in one seamless experience. Read the Holy Quran, listen to your favorite reciters, explore Hadith collections, and access daily Adhkar — all through a clean and intuitive interface.



\


\</div>

---

## 📱 Screenshots

Explore the application's interface and its main features.

\<div align="center">

### 🏠 Home & Quran

\<img src="screenshots/01_home.jpg" width="24%" alt="Home Screen"/> \<img src="screenshots/02_quran_surah_list.jpg" width="24%" alt="Quran Surah List"/> \<img src="screenshots/03_quran_surah_grid.jpg" width="24%" alt="Quran Surah Grid"/> \<img src="screenshots/04_reciter_selection.jpg" width="24%" alt="Reciter Selection"/>

### 🎧 Quran Listening

\<img src="screenshots/05_audio_player.jpg" width="24%" alt="Audio Player"/> \<img src="screenshots/06_background_playback_notification.jpg" width="24%" alt="Background Playback"/>

### 📚 Hadith

\<img src="screenshots/07_hadith_collections.jpg" width="24%" alt="Hadith Collections"/> \<img src="screenshots/08_hadith_reading.jpg" width="24%" alt="Hadith Reading"/> \<img src="screenshots/12_hadith_topics.jpg" width="24%" alt="Hadith Topics"/>

### 🤲 Daily Adhkar

\<img src="screenshots/09_adhkar_categories.jpg" width="24%" alt="Adhkar Categories"/> \<img src="screenshots/10_morning_adhkar.jpg" width="24%" alt="Morning Adhkar"/> \<img src="screenshots/11_after_prayer_adhkar.jpg" width="24%" alt="After Prayer Adhkar"/>

\</div>

---

## ✨ Features

### 📖 Holy Quran

- Browse Quranic Surahs with an organized interface.
- Explore Surahs through list and grid layouts.
- Enjoy a dedicated Quran reading experience.

### 🎧 Quran Audio

- Listen to Quran recitations from different reciters.
- Browse and select your preferred reciter.
- Dedicated audio player with playback controls.
- Background audio playback with Android media notification.

### 📚 Hadith

- Browse Hadith collections.
- Explore different Hadith topics.
- Read Hadith content through a dedicated interface.

### 🤲 Daily Adhkar

- Browse categorized Islamic remembrances.
- Access Morning Adhkar.
- Access After-Prayer Adhkar.

---

## 🛠️ Tech Stack

| Technology                    | Description                       |
| ----------------------------- | --------------------------------- |
| **Kotlin**                    | Primary programming language      |
| **Jetpack Compose**           | Modern declarative UI toolkit     |
| **Material 3**                | Modern Android UI components      |
| **Clean Architecture**        | Separation of concerns            |
| **Multi-Module Architecture** | Modular and maintainable codebase |
| **Hilt**                      | Dependency Injection              |
| **Kotlin Coroutines**         | Asynchronous programming          |
| **StateFlow**                 | Reactive state management         |
| **Retrofit**                  | REST API communication            |
| **Room**                      | Local database persistence        |
| **AndroidX Media3**           | Audio playback                    |
| **Navigation Compose**        | Screen navigation                 |
| **KSP**                       | Kotlin Symbol Processing          |

---

## 🏗️ Architecture

Dalil El Muslim follows **Clean Architecture** principles combined with a feature-based multi-module structure.

The architecture focuses on:

- Separation of concerns.
- Maintainable and scalable code.
- Reusability across features.
- Independent feature development.
- Clear separation between UI, business logic, and data layers.

### Project Structure

```text
DalilElmuslim/
│
├── app/
│
├── core_ui/
│   ├── components/
│   ├── theme/
│   └── ...
│
├── data/
│   ├── local/
│   ├── remote/
│   ├── repository/
│   └── ...
│
├── feature_home/
│   ├── presentation/
│   └── ...
│
└── feature_listening/
    ├── presentation/
    ├── domain/
    └── ...
```

---

## 🌐 APIs & Data Sources

The application integrates with external services to provide Quranic content and recitation data.

- [**MP3Quran API**](https://mp3quran.net/api/v3) — Reciter information and Quran audio resources.
- [**Al Quran Cloud API**](https://alquran.cloud/api) — Quranic content and Surah information, if used in the current implementation.

---

## 🚀 Getting Started

### Prerequisites

- Android Studio.
- JDK compatible with the project's Gradle configuration.
- Android SDK.
- Internet connection for remote content.

### Installation

1. Clone the repository:

```bash
git clone https://github.com/sayed938/DalilElmuslim.git
```

2. Open the project using Android Studio.

3. Wait for Gradle synchronization to finish.

4. Run the application on an Android emulator or physical device.

---

## 🎯 Project Goals

Dalil El Muslim aims to provide a simple and accessible Islamic companion while demonstrating modern Android development practices, including modular architecture, declarative UI, dependency injection, reactive programming, and media playback management.

---

## 👨‍💻 Developer

**Sayed Samir Attia**

Android Developer | Kotlin | Jetpack Compose

- **GitHub:** [@sayed938](https://github.com/sayed938)
- **LinkedIn:** [Sayed Samir Attia](https://linkedin.com/in/sayed-samir-105617202)

---

\<div align="center">

### 📖 Dalil El Muslim — دليل المسلم

*Made with ❤️ and Kotlin*

\</div>
