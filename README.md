# Z.A Auto Clicker

Starter Android project for a universal tap utility.

## Build from a phone with GitHub Actions
1. Create a new GitHub repository.
2. Upload the contents of this ZIP (not the enclosing folder) to the repository.
3. Open the **Actions** tab and enable Actions if GitHub asks.
4. Run **Build Z.A Auto Clicker APK** using **Run workflow** (or push to `main`).
5. Open the completed workflow run, then download the `ZA-Auto-Clicker-debug` artifact.
6. Extract the artifact ZIP and install `app-debug.apk`.

## First use
1. Open Z.A Auto Clicker.
2. Tap **Aktifkan Accessibility Service**.
3. Find Z.A Auto Clicker in Android Accessibility settings and enable it.
4. Return to the app and enter screen coordinates as `X,Y`. Multiple points: `X1,Y1;X2,Y2`.
5. Set interval and rounds, then tap **Mulai Auto Click**.

## Important limitations
- This is a starter build project, not a prebuilt APK. No APK has been built or tested on a physical device here.
- The tap interval is clamped to at least 100 ms.
- Coordinates are absolute screen pixels; screen resolution and orientation affect them.
- Android may restrict accessibility gestures or background operation in some apps.
- Use only where automation is allowed. Do not use it to bypass app protections, spam other users, or violate game rules.
