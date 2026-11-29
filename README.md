# PocketBoy GB

A retro-styled Game Boy / Game Boy Color emulator for Android phones and tablets, including the Lenovo M11.

This package rebrands and simplifies the official Android frontend from the MIT-licensed [Coffee GB](https://github.com/trekawek/coffee-gb) project (v2.1.10). It uses Coffee GB's Java emulation core and portable menu model, with the original DMG/GBC/SGB skins and touch controls.

## Features

- Game Boy (DMG), Game Boy Color (CGB), and Super Game Boy (SGB) emulation
- Retro hardware skins for portrait and landscape
- Touch D-pad, A/B, START/SELECT controls; optional gamepad support
- Open ROMs through the Android Storage Access Framework (no broad storage permission needed)
- Battery saves, save states, screenshots, and recent games
- OPTIMIZED FOR BOTH PHONES AND TABLETS

## Legal notice

This app contains **no ROMs**. You must own or otherwise be legally entitled to use any game ROM you load. Do not ask me to include copyrighted ROM files.

## Build an APK

### Option A — GitHub Actions (recommended)

1. Create a new GitHub repository.
2. Upload this folder's contents to the repository on `main` or `master`.
3. Go to **Actions → Build PocketBoy GB APK → Run workflow**.
4. When the run finishes, download the `pocketboy-gb-debug` artifact and unzip it.
5. Copy `app-debug.apk` to your phone/tablet and install it.

### Option B — Android Studio

1. Open this folder in Android Studio (Ladybug or newer).
2. Let Gradle sync.
3. Run **Build → Build Bundle(s)/APK(s) → Build APK(s)**.

## Install on the Lenovo M11

- Transfer the APK to the tablet (USB, cloud drive, or file manager).
- Open it and allow installation from unknown sources for your file manager/browser.
- Install, then open **PocketBoy GB**.
- Use the on-screen **Open ROM** action and pick a `.gb`, `.gbc`, or `.sgb` file from your storage.

## Controls

| Action | Control |
| --- | --- |
| Move | On-screen D-pad |
| A / B | On-screen A/B buttons |
| START / SELECT | On-screen utility buttons |
| Menu | On-screen menu button / device Back |
| Save/load state | In-screen pause menu |

## Credits and license

- Emulator core and original Android frontend: **Coffee GB** by Tomasz Rękawek — MIT License. See [LICENSE](LICENSE).
- Rebranding/build simplification: PocketBoy GB wrapper.

The upstream project URL is embedded in the app's About screen: `https://github.com/trekawek/coffee-gb`.
