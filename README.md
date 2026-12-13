# Flashback Settings

[![Modrinth](https://img.shields.io/modrinth/dt/flashback-settings?logo=modrinth&label=Modrinth)](https://modrinth.com/mod/flashback-settings)
[![Build](https://github.com/Ayden100yt/Flashback-Settings/actions/workflows/build.yml/badge.svg)](https://github.com/Ayden100yt/Flashback-Settings/actions/workflows/build.yml)
[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Discord](https://img.shields.io/badge/Discord-join-5865F2?logo=discord&logoColor=white)](https://discord.com/invite/2yjBf7mkyd)

A client-side Fabric add-on for [Flashback](https://modrinth.com/mod/flashback) that adds the settings Flashback is missing: choose where replays are saved, sort them into subfolders, record automatically, and keep your replay folder from growing forever.

▶️ [Showcase video](https://www.youtube.com/watch?v=jFsttqFE6CY)

![Replay folder settings](https://cdn.modrinth.com/data/cached_images/5a5ebc57954330bedf2026e5a34ac5c466701eab.png)

## Features

- **Custom replay folder** – save replays anywhere, e.g. another drive
- **Automatic subfolders** – sort replays by date, server and/or Minecraft version
- **Open Folder button** – open the current replay folder straight from Flashback's replay list
- **Auto-record** – start recording automatically on chosen servers or in singleplayer
- **Discard short replays** – throw away recordings shorter than a set length
- **Split long recordings** – save a new replay every set amount of time (like OBS auto-split), so long sessions stay easy to render
- **Storage limit** – cap the replay folder size in GB
- **Delete old replays** – remove replays older than a set number of days, with optional notifications
- **Tidier title screen** – moves Flashback's replay button into the bottom button bar
- **Two menu styles** – Vanilla or Fancy

![Subfolders](https://cdn.modrinth.com/data/cached_images/3d0e968f4a47cd3d7ac660eb3a75f89f5ffc82c2.png)

## Requirements

| Minecraft | Flashback | Fabric Loader | Java |
|-----------|-----------|---------------|------|
| 26.3      | ≥ 0.43.4  | ≥ 0.19.5      | 25+  |
| 26.2      | ≥ 0.43.3  | ≥ 0.19.5      | 25+  |

Also requires [Fabric API](https://modrinth.com/mod/fabric-api). Need an older Minecraft version? [Open an issue](https://github.com/Ayden100yt/Flashback-Settings/issues) and ask.

## Installation

1. Install Fabric Loader, Fabric API and Flashback.
2. Download the jar for your Minecraft version from [Modrinth](https://modrinth.com/mod/flashback-settings).
3. Put it in your `mods` folder.

## Opening the settings

Go to **Options → Controls → Key Binds**, find the **Flashback Settings** category, and bind a key to *Open Settings*. It is unbound by default.

## Configuration

Settings are saved to `config/flashbacksettings.json`. You can change everything in-game, but the file can also be edited directly:

| Option | Default | Description |
|--------|---------|-------------|
| `replayFolder` | `""` | Custom replay folder (empty = Flashback default) |
| `dynamicSubfolders` | `false` | Sort replays into subfolders |
| `subfolderByDate` / `subfolderByServer` / `subfolderByVersion` | `true` | Which subfolder levels to use |
| `minReplaySeconds` | `10` | Minimum length when discarding short replays (1–3600) |
| `autoSplitRecordings` | `false` | Split long recordings into separate replays |
| `splitIntervalMinutes` | `60` | Length of each part when splitting (1–1440) |
| `maxStorageGb` | `20` | Storage limit in GB |
| `maxReplayAgeDays` | `30` | Max replay age when deleting old replays |
| `menuStyle` | `"vanilla"` | `"vanilla"` or `"fancy"` |

## Building

Requires JDK 25.

    ./gradlew build -Pmc=26.2
    ./gradlew build -Pmc=26.3

On Windows, `build-all.bat` builds both versions. Jars end up in `build/libs/`.

## Support

- Bugs and ideas: [GitHub Issues](https://github.com/Ayden100yt/Flashback-Settings/issues)
- Chat: [Discord](https://discord.com/invite/2yjBf7mkyd)
- Support development: [Patreon](https://patreon.com/ayden100)

## License

MIT – see [LICENSE](LICENSE).
