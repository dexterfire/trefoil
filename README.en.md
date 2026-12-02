<div align="center">

<sub>[🇷🇺 Русский](README.md) · [**🇬🇧 English**](README.en.md)</sub>

# ☘️ Trefoil Plus

### T3 Code, within reach.

A native Android client for [T3 Code](https://github.com/pingdotgg/t3code). Check on your agents, answer approvals and keep threads moving from your phone — no laptop required.

[![Latest release](https://img.shields.io/github/v/release/dexterfire/trefoil-plus?label=release&color=2e7d32)](https://github.com/dexterfire/trefoil-plus/releases/latest)
![Android 10+](https://img.shields.io/badge/Android-10%2B-3ddc84?logo=android&logoColor=white)
![Kotlin · Jetpack Compose](https://img.shields.io/badge/Kotlin-Jetpack%20Compose-7f52ff?logo=kotlin&logoColor=white)
[![License: Apache-2.0](https://img.shields.io/badge/license-Apache--2.0-blue)](LICENSE)
[![Fork of Trefoil](https://img.shields.io/badge/fork-tajchert%2Ftrefoil-8957e5)](https://github.com/tajchert/trefoil)

**[⬇️ Download the APK](https://github.com/dexterfire/trefoil-plus/releases/latest)** · [Releases](https://github.com/dexterfire/trefoil-plus/releases) · [What “Plus” adds](#plus) · [Implementation status](docs/IMPLEMENTATION_STATUS.md)

<br>

<table>
  <tr>
    <td align="center"><img src="docs/screenshots/threads.png" width="260" alt="Thread list with Grok, Antigravity, Claude, Codex, Cursor and OpenCode threads grouped into Needs you, Working and Recent"></td>
    <td align="center"><img src="docs/screenshots/orchestration.png" width="260" alt="Claude Fable running Codex, Grok, Antigravity and Claude subagents in one turn"></td>
    <td align="center"><img src="docs/screenshots/agents.png" width="260" alt="Agents sheet listing each subagent with its provider, model and reasoning effort"></td>
  </tr>
  <tr>
    <td align="center"><sub><b>Every provider, one list</b></sub></td>
    <td align="center"><sub><b>Fable orchestrating subagents</b></sub></td>
    <td align="center"><sub><b>Agents across providers</b></sub></td>
  </tr>
</table>

<table>
  <tr>
    <td align="center"><img src="docs/screenshots/approval.png" width="260" alt="A Grok command approval card with Allow and Deny"></td>
    <td align="center"><img src="docs/screenshots/usage.png" width="260" alt="Limits for Claude, Codex, Cursor and Antigravity"></td>
  </tr>
  <tr>
    <td align="center"><sub><b>Approvals</b></sub></td>
    <td align="center"><sub><b>Limits, Antigravity included</b></sub></td>
  </tr>
</table>

<table>
  <tr>
    <td align="center"><img src="docs/screenshots/tablet.png" width="780" alt="Tablet layout with the navigation rail, the thread list and a conversation waiting for a command approval side by side"></td>
  </tr>
  <tr>
    <td align="center"><sub><b>Tablets: rail, threads and conversation together</b></sub></td>
  </tr>
</table>

<table>
  <tr>
    <td align="center"><img src="docs/screenshots/foldable.png" width="410" alt="Unfolded foldable with the thread list beside the threads that need you"></td>
  </tr>
  <tr>
    <td align="center"><sub><b>Foldables: two panes when unfolded</b></sub></td>
  </tr>
</table>

</div>

## 💡 In plain words

T3 Code is the desktop app where AI agents work: Claude, Codex, Grok, Cursor, OpenCode, Antigravity. They write code, run commands and now and then ask for permission — “may I run this command?”.

**Trefoil Plus** is the remote for that machine, in your Android phone. You see every thread, read what the agents answered, approve or deny, and send new work. The agent keeps running on your computer even after the app is closed.

No account and no server in between: the phone talks to your T3 server directly — over SSH, through a direct pairing link, or via T3 Connect.

## ✨ Highlights

- 🔐 **Connect your way.** SSH with password or private key, direct HTTPS pairing, or T3 Connect routes. No public endpoint or Tailscale needed over SSH.
- 🧵 **Your threads, at a glance.** Shelves for Needs you, pinned, working, snoozed, settled and archived threads, with provider icons and live work timers.
- 💬 **Full conversations.** Collapsible work groups, command, file and search activity, Markdown, copy controls and inline images.
- ⚡ **Steer running agents.** Send, steer or queue follow-ups while an agent works, stop a turn, and answer approvals and questions.
- 🖥️ **Remote screens.** Watch and control browser tabs and attached devices, with an immersive full-screen mode.
- 🌐 **Dev servers.** Open servers running on the host in an in-app browser, or forward them to your phone's `localhost`.
- 📊 **Limits and usage.** Provider limits, cost and token usage, plus a home-screen widget.
- 🌗 **Made for Android.** Phone, tablet and foldable layouts, keyboard shortcuts, light and dark themes, encrypted drafts and credentials.

> [!NOTE]
> **Early release.** Attachment uploads, full Markdown, diffs, shell terminals, remote push notifications, T3 Connect relay sign-in and iOS are still planned. See [current limits](docs/IMPLEMENTATION_STATUS.md).

<a id="plus"></a>

## 🧬 What “Plus” adds

Trefoil Plus is a fork of [Trefoil](https://github.com/tajchert/trefoil). It does not change the protocol; it changes the day-to-day work around it: the language, the order of the list, the look of a project, and its own build channel. Same protocol — T3 orchestration V2 — same server, contract pinned in [`protocol/`](protocol/SPEC.md).

<table>
  <tr>
    <td align="center"><img src="docs/screenshots/projects.png" width="260" alt="The thread list grouped into projects: a pinned project with its teal stripe and icon, two more folded into headers"></td>
    <td align="center"><img src="docs/screenshots/settings.png" width="260" alt="The settings screen: order of pinned and other projects, thread order, list height, six theme families, brightness, tablet mode"></td>
  </tr>
  <tr>
    <td align="center"><sub><b>Projects as folders: colour, icon, folding</b></sub></td>
    <td align="center"><sub><b>Settings Trefoil does not have</b></sub></td>
  </tr>
</table>

### 🇷🇺 Russian is the primary language

- Russian lives in `values/`, so it is the default: the app speaks Russian even on an English system.
- English is a full mirror in `values-en/` over the same keys.
- On Android 13+ the language is chosen per app (`locales_config`: `ru`, `en`) without touching the system locale.
- The `UiStringLiteralGuardTest` guard scans `ui/`, `widget/` and `notifications/` and fails on a new string literal: new text only goes to resources, including `contentDescription`, tooltips and `stateDescription` for screen readers.
- T3 terminology is translated once and used on every screen: `working → Работает`, `waiting → Ожидает`, `queued → В очереди`, `settled → Завершён`, `snoozed → Отложен`, `pinned → Закреплён`, `archived → В архиве`, `thread → тред`, `turn → ход`, `machine → машина`, `dev server → dev-сервер`, `port forward → проброс порта`.
- Strings that come from the server (thread and project names, provider errors) are not translated: they are data, not interface.

### 🗂️ Projects as folders, each with a look

- The list is grouped by project; a project header folds, and every project remembers its own fold: a fresh install shows everything open, so the screen is never empty.
- A project can be pinned to the top. Ordering is chosen separately for pinned projects and for the rest: by activity, alphabetically, or as the server sends it.
- Threads inside a project are ordered by activity or by creation date.
- Every project carries a colour — 6 palettes (amber, pink, teal, blue, violet, slate) — and one of 14 icons (folder, home, terminal, branch, bolt, star, shield, globe, cube, server, database, cloud, gamepad, music). The colour is stored by palette id, not by index, so reordering the palette never repaints a saved project.
- A thread that lost its project does not vanish: it lands in the “Без проекта” group.

### ⚙️ The settings screen

Built from scratch, and every control writes through immediately, so leaving the screen mid-edit loses nothing:

- **List order.** Pinned and other projects separately, thread order inside a project, and list height: compact, normal, detailed.
- **Appearance.** Six theme families previewed in their real colours (Trefoil, T3 Midnight, Claude, Hermes, Violet, Teal), so the choice is made by looking, not by name.
- **Brightness.** System, dark, light, independent of the system setting.
- **Tablet mode on a phone.** A forced navigation rail and a 320–1600 dp window-width slider that writes exactly the value the real layout policy reads, so the tablet UI that appears is the real one.

### ⌨️ Composer: skills and commands from the keyboard

- `$` offers skills, `/` offers the server's slash commands. Suggestions filter by the typed prefix (a prefix match sorts first) and duplicate names collapse, because the server resolves the first one anyway.
- The list is capped at eight rows and driven by the arrow keys, Enter and Tab, so it never has to be caught with a finger.
- A path such as `/usr/bin` is not a command: a slash inside a path does not open the popover.

### 🤖 Its own build channel

- A separate `applicationId` (`com.tajchert.trefoil.plus`) and the “Trefoil Plus” name: it installs **next to** the original and never updates it — separate data, widgets and shortcuts.
- CI on every push to `main`: `build` assembles the debug and the signed release APK from repository secrets, `publish` refreshes the rolling [“Latest build” release](https://github.com/dexterfire/trefoil-plus/releases/tag/latest-build) with `trefoil-plus-latest.apk`, `verify` runs the tests and `lintDebug`.
- 361 Compose screenshot baselines (including this README's own frames), the string guard, and connection tests without wall-clock races.

> **Compatibility.** Plus is the same T3 client: protocol V2, the same server, the same machine. Both apps can be installed and connected at the same time.

## 🧾 Where this project comes from

Trefoil Plus is not written from scratch: it is an honest fork, and all of its code grew out of open projects. Here is who contributed what, and what it is used for.

| Source | License | What is used and why |
|---|---|---|
| **[tajchert/trefoil](https://github.com/tajchert/trefoil)** — the fork base | Apache-2.0 | The working Android client for T3 Code: `core/model`, `core/protocol`, `core/ssh`, `core/session`, the Compose UI, the SSH session, screens and widgets. The whole app skeleton comes from here. |
| **[pingdotgg/t3code](https://github.com/pingdotgg/t3code)** — T3 Code | MIT | The orchestration protocol contract (V2, pinned in [`protocol/`](protocol/SPEC.md)), the semantics of threads, turns and approvals, the mobile presentation reference, provider marks and the trusted pixel-stream viewers. |
| **[tajchert/flocket](https://github.com/tajchert/flocket)** — Flocket | Apache-2.0 | Android build infrastructure, design, security and SSH patterns, and test fixtures. |
| **[Effect](https://effect.website) 4.1.2** | MIT | Runtime and Schema inside the bundled remote-screen viewers. |
| **Inter, JetBrains Mono** | SIL OFL 1.1 | The UI and code typefaces. |

Full attribution notices live in [`NOTICE`](NOTICE) and [`licenses/`](licenses), including [`T3-Code-MIT.txt`](licenses/T3-Code-MIT.txt).

## 🚀 Get started

1. Install the [signed release APK](https://github.com/dexterfire/trefoil-plus/releases/latest) on Android **10 or newer**.
2. Make sure T3 Code is installed and running on your machine. Trefoil never installs, updates or restarts it.
3. Open Trefoil Plus and connect with one of the options below.

<details>
<summary><b>🔑 Over SSH</b></summary>

<br>

Choose **Connect over SSH**, enter the host or IP, your SSH username and a password or private key, then verify the server fingerprint. Trefoil finds the running T3 server, gets its pairing credential and carries all HTTP and WebSocket traffic inside SSH.

- Saving login credentials is optional; without it, reconnecting asks again.
- Advanced settings support a custom T3 data directory and executable.
- A changed SSH host key blocks authentication.

</details>

<details>
<summary><b>🔗 Direct pairing</b></summary>

<br>

1. Create a direct pairing link in your T3 environment.
2. In Trefoil Plus, choose **Pair an environment**, paste the link and name it.

HTTPS endpoints must be reachable from your phone with a trusted certificate. HTTP is accepted only on literal private IPv4 LAN addresses, after you turn on **Allow unencrypted HTTP on this private network** for that environment. Public internet HTTP is always blocked. Trefoil speaks T3 orchestration protocol **V2**, pinned to the [documented contract](protocol/SPEC.md).

</details>

<details>
<summary><b>🛰️ T3 Connect</b></summary>

<br>

Turn on **T3 Connect** in T3 Code under **Settings → Sharing & access** and pair Trefoil Plus once from any address. Trefoil then learns the LAN, Tailscale and tunnel addresses, tries them in that order and switches back to a faster route when one answers. Relay sign-in, remote push notifications and QR scanning are not supported yet. See [T3 Connect routes](docs/T3_CONNECT_TUNNEL.md).

</details>

<details>
<summary><b>⚙️ Beyond the basics</b></summary>

<br>

- **Stay connected in background.** The off-by-default toggle keeps a live connection (and automatic reconnect) going while you use other apps, instead of disconnecting after 60 seconds. It runs a foreground service with an ongoing notification and a Disconnect action. A separate **Notify about agent activity** setting (on by default) posts local notifications for: approval needed, waiting for input, agent finished or failed.
- **Files and downloads.** Agent file links and attachments download to **Downloads/Trefoil**, open and share. APK cards open Android's installer.
- **Remote screens.** **Screen sessions** in a thread's toolbar open its browser tabs and attached devices; **Enter full screen** hides app and system chrome. Controls include explicit takeover and release, back/forward/reload, text and device rotation. Media stays on your validated connection, including SSH, and gestures are never replayed after a reconnect.
- **Dev servers.** **Dev servers** in the app menu, or the **Dev server** chip in a thread header, list servers listening on the host with port, process and the agent that started them. **Open** forwards a port into the in-app browser, **Open in browser** forwards it to `http://localhost:<port>/`. Forwards are started by you, never restart after a drop, and close with the connection.

</details>

## 🛠️ Build from source

Requires Java **21** and Android SDK platform **37.0**. Set `ANDROID_HOME`, or `sdk.dir` in the ignored `android/local.properties`.

```sh
cd android
./gradlew :core:model:test :core:ssh:test :core:protocol:test :core:session:test :app:testDebugUnitTest :app:lintDebug :app:assembleDebug
```

The debug APK lands in `android/app/build/outputs/apk/debug/app-debug.apk`.

For a signed release, configure the ignored `android/keystore.properties`, then run:

```sh
cd android
./gradlew :app:testDebugUnitTest :app:lintRelease :app:assembleRelease
```

Screenshot tests: `./gradlew :app:testDebugScreenshotTestDefaultTestSuite` validates, `:app:updateDebugScreenshotTestDefaultTestSuite` re-records — see [docs/SCREENSHOT_TESTING.md](docs/SCREENSHOT_TESTING.md).

Hooks: `scripts/install-hooks.sh` enables the versioned git hooks. `pre-commit` runs the guards for the files you touched (text only in resources, both locales complete, the Russian-literal budget, README and screenshots); `pre-push` runs the whole gate: every module's tests, lint and the screenshot baselines. CI checks the same set.

## 🛡️ Security and privacy

- Tokens are encrypted with Android Keystore and excluded from backups.
- Forgetting an environment removes its local credentials; revoke the session in T3 to revoke server access.
- Remote work continues when Trefoil is closed.
- Uncertain writes are never replayed automatically. Check the conversation before retrying.
- SSH host keys are verified before authentication; a changed key fails closed.

## 🗂️ Project layout

| Path | Purpose |
|---|---|
| `android/core/model` | Native client contract and immutable state |
| `android/core/protocol` | Effect RPC wire handling |
| `android/core/ssh` | Verified SSH login, discovery, commands and loopback forwarding |
| `android/core/session` | Authorization, subscriptions and commands |
| `android/app` | Compose UI, lifecycle, encrypted credentials, widgets and localization |
| `protocol` | Platform-independent contract and fixtures for future iOS |
| `docs` | Implementation status, localization, releases, screenshot tests, ADRs and notes |

Application ID: `com.tajchert.trefoil.plus`.

📚 [Signing and releases](docs/RELEASING.md) · [Localization](docs/LOCALIZATION.md) · [Screenshot testing](docs/SCREENSHOT_TESTING.md) · [Live T3 interoperability check](docs/reference/live-wire-validation.md)

## 📄 License

[Apache-2.0](LICENSE) · [Notices](NOTICE) · [T3 Code attribution (MIT)](licenses/T3-Code-MIT.txt)

<sub>Trefoil Plus is an independent client for T3 Code and a fork of Trefoil. T3 Code is a project of T3 Tools Inc.</sub>

<div align="center">

<br>

### 🔗 Public repository

**[Trefoil Plus → github.com/dexterfire/trefoil-plus](https://github.com/dexterfire/trefoil-plus)**

<sub>[🇷🇺 Читать по-русски](README.md)</sub>

</div>
