# CycleCam Remote

Initial Wear OS project scaffold for a Samsung Galaxy Watch 4.

## Intended camera targets
- GoPro HERO11 Black
- Insta360 X6

## Current status

This ZIP contains a starter Android/Wear OS project and a GitHub Actions workflow that builds a **debug APK**. It is not yet a working camera remote: the on-watch screen is a UI shell, and the Connect buttons are intentionally disabled.

Camera control still needs protocol implementation and testing against both physical cameras. The intended architecture is direct watch-to-camera communication, with no phone relay during operation. Simultaneous start/stop would be best-effort, not frame-accurate synchronization.

## Build with GitHub Actions

1. Upload the contents of this ZIP into the root of your GitHub repository.
2. Open the repository's **Actions** tab.
3. Select **Build CycleCam Remote APK** and run it, or let it run after the push.
4. Open the completed workflow run.
5. Under **Artifacts**, download `cyclecam-remote-debug-apk`.

The APK is a debug build for initial installation/testing, not a Play Store release.
