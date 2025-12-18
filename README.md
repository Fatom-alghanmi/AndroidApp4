# City Explorer App

## 📱 Overview

City Explorer is an Android application that allows users to explore cities around the world, view details and fun facts, mark favorites, and add new cities. The app uses fragments, a toolbar with a back arrow, and bottom navigation for smooth navigation.

---

## ✨ Features

* View a list of cities with images
* Tap a city to see its description and fun facts
* Add new cities using a dialog
* Mark/unmark cities as favorites
* View all favorite cities in one place
* Persistent data (cities & favorites are saved even after app restart)
* Toolbar back arrow for easy navigation
* Bottom navigation for main sections

---

## 🧱 App Structure

### Activities

* **MainActivity**

  * Hosts the Toolbar, Fragment container, and BottomNavigationView
  * Handles fragment navigation
  * Controls the toolbar back arrow behavior

### Fragments

* **DestinationListFragment** – Displays all cities
* **DetailFragment** – Shows city details
* **FavoriteFragment** – Displays favorite cities

### Adapters

* **DestinationAdapter** – RecyclerView adapter for city lists

### Models

* **Destination** – Data class holding city information

### Utils

* **DestinationRepository** – Manages city list and saves/loads cities
* **FavoriteManager** – Handles favorite city persistence

---

## 🧭 Navigation

* **Bottom Navigation**

  * Cities
  * Favorites
  * Add City

* **Toolbar Back Arrow**

  * Always visible
  * Allows users to return to the previous screen

---

## 💾 Data Persistence

* Cities and favorites are saved using SharedPreferences
* Data is loaded when the app starts
* Added cities remain available after closing and reopening the app

---

## ➕ Adding a City

1. Tap the **Add City** button in bottom navigation
2. Enter city name, country, description, and fun fact
3. Press **Add**
4. The city is added to the list and saved automatically

---

## 🛠️ Technologies Used

* Kotlin
* Android Fragments
* RecyclerView
* Material Design Components
* SharedPreferences

---

## 🚀 How to Run

1. Open the project in Android Studio
2. Sync Gradle files
3. Run the app on an emulator or physical device

---

## 📌 Notes

* Default images are used if no matching city image is found
* Toolbar back arrow remains fixed and easy to click

---

## 👩‍💻 Author

Developed as part of an Android course project.
