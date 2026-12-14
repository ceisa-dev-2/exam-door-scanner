# Exam proctor ID: camera gate

Watches the live camera at the exam hall door and reports one decision per candidate per cooldown window.

- [Setup](#setup)
- [Questions](#questions)
- [Files](#files)

## Setup

The SDK is not in this repo. Get it from FaceOnLive (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and put the aar in `app/libs/`. Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`. Sync Gradle in Android Studio (JDK 17). Run it on a real arm64 phone. The emulator camera is not good enough for liveness. Grant the camera permission and stand in front of the phone. The banner changes when someone is recognised.

## Questions

### What if the registration photo is old?

Run enrolment again from a fresh capture on the day. A stale photo is the most common cause of honest candidates failing.

### Why does it sometimes take two seconds?

The frame gap, engine time and the liveness check add up. Raise the gap if the phone gets warm.

### Does it need internet?

Not for the face check. Recognition and liveness run on the phone through the FaceOnLive SDK. Nothing in this project makes a network call.

### Is this production ready?

Still being filled in. The roadmap below is what I intend to do next.

## Files

- `App.kt`
- `FaceSdk.kt`
- `GateController.kt`
- `MainActivity.kt`
- `Policy.kt`
- `Ui.kt`

If a face check is only one step in your onboarding (ID scan, liveness, then match), the [idv-agent](https://github.com/faceonlive/idv-agent) repo chains those together on the server side.
