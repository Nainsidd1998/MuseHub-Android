# Muse Hub — Android prototype (0.1)

This is an **early source prototype**, not a finished APK and not yet a verified multi-account Muse client.

## What is included
- WhatsApp-inspired Android chat/contact list.
- Editable channel names (up to 30 account slots).
- Separate Android process + WebView data directory for each account slot.
- Opens the official Muse website (`https://muse.ai/`) in that slot's WebView.
- No Meta passwords are stored by this app.

## Critical limitations
1. Meta does not currently document a public third-party API for embedding and controlling multiple Muse accounts in a custom chat client. This prototype therefore uses the official Muse website UI, not a private API.
2. Android process/WebView profile separation is implemented as a prototype and must be tested on the target phone and against Meta's sign-in rules. OAuth providers may reject embedded WebViews; if so, the sign-in flow must use an approved external browser flow and the unified chat view may not be possible.
3. Voice-note recording is implemented as local AAC/M4A recording plus Android share sheet; direct in-chat delivery to Muse remains unverified. Muse's own voice feature can be used where Meta enables it. A native voice-note recorder is included: it records AAC/M4A locally and opens Android's share sheet. Whether Muse accepts a shared audio file depends on the Muse app/site's supported share/upload behavior; this is not yet verified as an in-chat send. Muse's own voice mode remains the supported direct voice conversation where enabled.
4. This prototype does not bypass Muse usage limits or account restrictions.
5. The app currently starts with 15 sample channel rows. Add Channel creates up to 30 slots. Channel labels are stored locally.

## Build
Open this folder in Android Studio (Hedgehog or newer), allow Gradle sync, then Build > Build Bundle(s) / APK(s) > Build APK(s).
The APK output is normally:
`app/build/outputs/apk/debug/app-debug.apk`

## Security
- Do not share your Meta password with anyone.
- Sign in only on Meta's official Muse domain.
- Keep Android screen lock enabled.
- This prototype does not save passwords. WebView cookies are stored in the app's private data directories.

## Next milestones
- Test account isolation on a real Android device.
- Test whether Muse accepts login inside the embedded WebView.
- Implement native voice recording and test supported audio upload / voice mode.
- Add channel avatars, rename/delete, account health indicators, and backup/export.
- Only call it production-ready after those tests pass.
