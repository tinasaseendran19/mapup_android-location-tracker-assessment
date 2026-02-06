# My GPS Tracker App

## Overview
This is a native Android GPS Location Tracker application built using **Kotlin**.  
It demonstrates proficiency in native Android development, background services, local data persistence, and Google Maps integration.  

The app tracks the user's location continuously, stores session data locally, and displays route information on a map. Bonus features include exporting session data as CSV and dark mode support.

---

## Features

### Core Features (Must Have)
| Feature | Description |
|---------|-------------|
| **Location Tracking Service** | A foreground service that continuously tracks user location |
| **Background Persistence** | Tracking continues even when the app is backgrounded or removed from recents |
| **Persistent Notification** | Displays a notification while tracking is active with a "Stop" action |
| **Local Storage** | GPS tracks are stored locally, organized by session |
| **Session History** | View a list of all previous tracking sessions |
| **Session Details** | View detailed GPS track for any saved session |
| **Map Visualization** | Display tracked route on a map


🔗 GitHub Repository
https://github.com/tinasaseendran19/mapup_android-location-tracker-assessment

🎥 Live Demo Video (30–45 mins)
https://drive.google.com/file/d/1ZbYTRMDs-KYayqEDFDOs2YDYJPsrMhON/view?usp=sharing

🧭 Project Overview

This application allows users to:

Start a GPS tracking session

Track location continuously in the background using a foreground service

Persist location data locally per session

View past sessions with distance & duration

Visualize recorded routes on Google Maps

Export session data to CSV format

The app is designed to survive app backgrounding and removal from recents while tracking is active.

✅ Core Features (Must Have)
📌 Location Tracking Service

Uses Foreground Service

Tracks GPS location continuously

High accuracy with jitter & accuracy filtering

🔄 Background Persistence

Tracking continues when:

App is backgrounded

App is removed from recent apps

Service runs independently of UI lifecycle

🔔 Persistent Notification

Shows active tracking notification

Includes Stop Tracking action

Allows stopping the session without opening the app

💾 Local Storage

Uses Room Database

Data stored locally on device

Session-based organization:

SessionEntity

LocationEntity

🗂 Session History

Displays list of all completed sessions

Shows:

Start time

End time

Duration

Total distance

🗺 Session Details

Click any session to view details

Shows:

Route drawn on Google Map

Start & end markers

Distance & duration summary

⭐ Bonus / Extra Features Implemented
📤 Export to CSV (Completed)

Export session GPS points as CSV

Includes:

Latitude

Longitude

Timestamp

File can be shared via file manager / Drive / email

🌗 Dark Mode Support

Supports system light/dark theme

📍 GPS Accuracy Handling

Filters:

Poor accuracy locations

GPS jitter (minimum distance threshold)

🧱 Architecture & Tech Stack
📐 Architecture

MVVM

Jetpack Compose UI

Room Database

Kotlin Coroutines & Flow

🛠 Tech Stack

Kotlin

Jetpack Compose

Room (SQLite)

Google Maps SDK

FusedLocationProviderClient

Foreground Service

StateFlow / Flow

Material 3

🗂 Project Structure
com.mapup_assessment.mygpstracker
│
├── data
│   ├── dao
│   ├── entity
│   └── db
│
├── service
│   └── LocationTrackingService
│
├── ui
│   ├── screens
│   ├── viewmodel
│   ├── navigation
│   └── theme
│
└── MainActivity.kt

🗺 Google Maps API Setup (Important)

🔐 API key is NOT hardcoded

Step 1: Add API key to local.properties
MAPS_API_KEY=YOUR_GOOGLE_MAPS_API_KEY

Step 2: app/build.gradle.kts
defaultConfig {
    manifestPlaceholders["MAPS_API_KEY"] =
        project.findProperty("MAPS_API_KEY") ?: ""
}

Step 3: AndroidManifest.xml
<meta-data
    android:name="com.google.android.geo.API_KEY"
    android:value="${MAPS_API_KEY}" />


✔️ This ensures the API key is secure and not committed to GitHub

▶️ How to Run the App

Clone the repository

Open in Android Studio

Add Google Maps API key in local.properties

Sync Gradle

Run on a physical device (GPS required)

📱 App Flow

Launch app

Grant location permission

Start tracking session

Move physically → GPS points recorded

App can be backgrounded or removed from recents

Stop tracking via notification

View session history

Open session → route shown on map

Export session as CSV (optional)

⚠️ Known Limitations

No TollTally API integration (time constraint)

Battery optimization exemptions not fully handled

No GPX export (CSV only)

No cloud sync (local storage only)

🚀 Improvements & Roadmap

With more time, I would:

Integrate TollTally API

Add battery optimization handling

Add GPX export

Improve UI polish & animations

Add dashboard stats

Improve error handling for GPS signal loss

Optimize database queries for large sessions

🎥 Video Submission

The demo video includes:

Permission flow

Live tracking

Background tracking proof

Stop via notification

Session history

Route rendering

Code walkthrough

Limitations & future plan

🔗 Video Link
https://drive.google.com/file/d/1ZbYTRMDs-KYayqEDFDOs2YDYJPsrMhON/view?usp=sharing

👤 Author

Tina Saseendran
Android Developer (Kotlin)
