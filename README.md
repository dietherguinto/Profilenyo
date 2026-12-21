# Profilenyo

An Android app that makes profiling people quick: each user gets a personal QR code, and establishments scan it instead of having visitors fill in forms by hand.

![Profilenyo screens](https://ditho.dev/images/project-overview/profilenyo.webp)

Built in 2022, during the pandemic, when places had to record who came in and when.

## What it does

- Sign up and log in with email and password (Firebase Authentication).
- Each user has a profile (name, birth date, phone number, address) and a unique QR code.
- Scanning someone's QR code shows their profile and records the visit, with the time they came in.
- Profiles and visit history are stored in the cloud (Firebase Realtime Database), so they can be reached from any device.

## Tech stack

- Java, Android SDK (min SDK 24, target SDK 31)
- Firebase Authentication, Realtime Database and Storage
- ZXing Android Embedded and Code Scanner for QR codes
- Material Components

## Running it

1. Open the project in Android Studio.
2. Create your own Firebase project with an Android app for the package `com.e.profilenyooop`, enable Email/Password sign-in and the Realtime Database, and replace `app/google-services.json` with the one Firebase gives you.
3. Run on a device or emulator with a camera.

The Firebase project this build was made for may no longer be active, so step 2 is needed to use the app.

## Credits

Built by Diether Cayl Guinto with Jan Lui Saddi.
