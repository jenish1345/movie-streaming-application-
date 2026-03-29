# MovieStream Android App

A complete movie streaming application for Android with video playback functionality.

## Features

- Browse movies in a grid layout
- View detailed movie information
- Stream videos using ExoPlayer
- Material Design UI with dark theme
- Landscape video playback
- Image loading with Glide

## Tech Stack

- Kotlin
- Android SDK (API 24+)
- ExoPlayer for video streaming
- Glide for image loading
- Material Components
- ViewBinding

## Project Structure

```
app/
├── src/main/
│   ├── java/com/moviestream/app/
│   │   ├── data/
│   │   │   ├── Movie.kt
│   │   │   └── MovieRepository.kt
│   │   └── ui/
│   │       ├── MainActivity.kt
│   │       ├── MovieAdapter.kt
│   │       ├── MovieDetailActivity.kt
│   │       └── PlayerActivity.kt
│   ├── res/
│   │   ├── layout/
│   │   ├── values/
│   │   └── mipmap/
│   └── AndroidManifest.xml
└── build.gradle
```

## Setup Instructions

1. Open the project in Android Studio
2. Sync Gradle files
3. Run the app on an emulator or physical device (API 24+)

## Sample Movies

The app includes 4 sample movies from Blender Foundation:
- Big Buck Bunny
- Elephant Dream
- Sintel
- Tears of Steel

## Permissions

- INTERNET: Required for streaming videos
- ACCESS_NETWORK_STATE: Check network connectivity

## Build

```bash
./gradlew assembleDebug
```

## Notes

- Uses free sample videos for demonstration
- Requires internet connection to stream videos
- Optimized for phones and tablets
