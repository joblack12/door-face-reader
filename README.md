# Camera gate for the entrance door

Watches the live camera at the entrance door and reports one decision per member per cooldown window.

Work in progress. Things move around between releases.

## Run it

1. `app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
2. You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`.
3. Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
4. Plug in an arm64 phone and run the `app` configuration.
5. Grant the camera permission and stand in front of the phone. The banner changes when someone is recognised.

## Before you use this for real

- [ ] Get consent and write down how long you keep each member's face
- [ ] Measure the threshold on your own devices and lighting (the numbers here are a first guess)
- [ ] Provide a path for people the camera fails; a face check should never be the only way in
- [ ] Remove `allowBackup`-style leaks: check where the gallery and logs end up on the device
- [ ] Re-test after every SDK update, and pin the aar version you ship
- [ ] The tablet sits near a window in a lot of spaces. Backlight is the usual cause of misses, so angle it away from the glass.

## Credits

Face matching and liveness come from the FaceOnLive Android SDK, so the images never leave the phone: [Face-Recognition-SDK-Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android).

Want the document and the face checked together? That is what [idv-agent](https://github.com/faceonlive/idv-agent) is for.
