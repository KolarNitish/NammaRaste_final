# Namma Raste Health 🛣️
### Android App | MindMatrix VTU Internship | Project #33
**Infrastructure Domain | Kotlin + MVVM + Room DB + Google Maps**

---

## ✅ QUICK SETUP GUIDE (Follow Every Step)

### STEP 1 — Open Project in Android Studio
1. Extract the ZIP
2. Open **Android Studio** → `File → Open`
3. Select the **NammaRaste** root folder (the one containing `build.gradle`)
4. Wait for **Gradle sync** to finish (may take 2–5 minutes first time)

---

### STEP 2 — Get a Google Maps API Key (FREE)
1. Go to → https://console.cloud.google.com/
2. Create a new project (e.g. "NammaRaste")
3. Enable **"Maps SDK for Android"** from the APIs & Services library
4. Go to **Credentials** → Create → **API Key**
5. Copy your API Key (looks like: `AIzaSyXXXXXXXXXXXXXXXXXXXXXX`)

---

### STEP 3 — Add Your API Key
Open `app/build.gradle` and replace:
```
manifestPlaceholders = [MAPS_API_KEY: "YOUR_GOOGLE_MAPS_API_KEY_HERE"]
```
with your actual key:
```
manifestPlaceholders = [MAPS_API_KEY: "AIzaSyYOURACTUALKEYHERE"]
```
Then **Sync Now** when Android Studio prompts.

---

### STEP 4 — Add RecyclerView Layout Managers
The RecyclerViews need `LinearLayoutManager` set in code. These are already done inside each Fragment. No action needed.

---

### STEP 5 — Run the App
- Connect a real Android phone (API 24+) OR use an emulator with **Google Play Services**
- Click the ▶ **Run** button
- On first launch, 10 seed roads (Mysuru district, Karnataka) are auto-loaded

---

## 📱 APP FEATURES IMPLEMENTED

| Feature | Status |
|---|---|
| Road Directory with live search | ✅ |
| Damage Report Form | ✅ |
| Auto GPS Capture (FusedLocationProvider) | ✅ |
| Camera Photo Evidence (CameraX + FileProvider) | ✅ |
| Auto Timestamp (SC-01) | ✅ |
| Health Auto-Recalculation GREEN/YELLOW/RED (SC-02) | ✅ |
| Dashboard with stat cards (SC-03) | ✅ |
| Google Maps Health Polylines | ✅ |
| Contractor Info Display | ✅ |
| Report History (10 recent reports) | ✅ |
| Road Detail View | ✅ |
| Best Roads Success Map | ✅ |
| Room DB Offline-First | ✅ |
| Bottom Navigation | ✅ |
| MVVM + Repository Architecture | ✅ |

---

## 🏗️ PROJECT STRUCTURE

```
NammaRaste/
├── app/src/main/
│   ├── java/com/nammaraste/health/
│   │   ├── MainActivity.kt
│   │   ├── data/
│   │   │   ├── db/         → AppDatabase, RoadDao, DamageReportDao
│   │   │   ├── model/      → Road.kt, DamageReport.kt
│   │   │   └── repository/ → RoadRepository.kt
│   │   ├── ui/
│   │   │   ├── adapter/    → RoadAdapter, RecentReportAdapter, TopRoadAdapter
│   │   │   ├── dashboard/  → DashboardFragment + ViewModel
│   │   │   ├── directory/  → DirectoryFragment + ViewModel
│   │   │   ├── report/     → ReportFragment + ViewModel
│   │   │   ├── map/        → MapFragment + ViewModel
│   │   │   └── detail/     → RoadDetailFragment + ViewModel
│   │   └── utils/          → DateUtils, ViewModelFactory
│   └── res/
│       ├── layout/         → All XML layouts
│       ├── navigation/     → nav_graph.xml
│       ├── menu/           → bottom_nav_menu.xml
│       ├── drawable/       → Health badge backgrounds
│       ├── values/         → colors, strings, themes
│       └── xml/            → file_paths.xml (FileProvider)
```

---

## 🔑 SUCCESS CRITERIA MET

**SC-01** — Every report stores `System.currentTimeMillis()` and displays as `dd MMM yyyy, hh:mm a`  
**SC-02** — Health recalculates after each submission: GREEN(0–1), YELLOW(2–4), RED(5+) reports within 1km  
**SC-03** — Dashboard with stat cards, colour-coded badges, Google Maps polylines

---

## ⚠️ COMMON ISSUES & FIXES

**Gradle sync fails**
→ Go to `File → Settings → Build → Gradle` → Set Gradle JDK to 17

**Maps shows grey/blank**
→ Your API key is missing or wrong. Check Step 3 above.

**GPS returns null on emulator**
→ Use a real device, OR in emulator: `... → Location` and set a mock location

**Room build error (kapt)**
→ Make sure you're using JDK 17. In Android Studio: `File → Project Structure → SDK Location → Gradle JDK`

**"Cannot resolve symbol" errors after opening**
→ Click `File → Sync Project with Gradle Files` and wait for sync to complete
