<img align="right" src="screenshots/para-pack-icon.png" alt="Para Pack icon" width="88">

# Para Pack

Para Pack is an Android icon collection that brings an iPhone-inspired look to compatible launchers. It keeps the experience focused on two things: finding the icons you want and applying the pack.

<p align="center">
  <img src="screenshots/home.png" alt="Para Pack home and icon artwork" width="230">
  <img src="screenshots/browse.png" alt="Searchable four-column icon gallery" width="230">
  <img src="screenshots/apply.png" alt="Launcher selection screen" width="230">
</p>

## What I worked on

- Curating the collection and preparing icons with consistent framing and finish.
- Designing the home screen and tuning the four-column gallery for comfortable scanning.
- Matching artwork to Android launcher entries and checking the screens on a phone.

## How to use it

Open **Browse icons** to see the collection or **Apply pack** to find a compatible launcher. Some launchers apply icon packs from their own appearance settings.

## Build from source

Use Android Studio with JDK 17 and Android SDK 36, or run `./gradlew assembleDebug`. The debug APK is written to `app/build/outputs/apk/debug/`.

The app uses CandyBar FOSS for its icon browser and launcher integrations. [LICENSE.md](LICENSE.md) contains the inherited source license and copyright notice. App logos and artwork belong to their respective owners.
