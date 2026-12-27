# Slyx for Android

Slyx is an independent Android messaging client built from the open-source AyuGram4A codebase, itself derived from exteraGram and Telegram for Android.

The goal of this fork is to provide a distinct Slyx identity and interface while retaining the underlying Telegram messaging capabilities.

## Project status

- Android application ID: `com.slyx.messenger`
- Launcher name: `Slyx`
- Source branch: `rewrite`
- Current build path: GitHub Actions manual workflow
- Current CI signing: temporary Android debug key for testing only
- A public-release signing key and final Slyx launcher artwork have not yet been configured.

## Build from GitHub Actions

See [docs/GITHUB_ACTIONS_BUILD.md](docs/GITHUB_ACTIONS_BUILD.md). The workflow requires private repository secrets for Telegram API credentials, Google Maps, and a Firebase configuration registered for `com.slyx.messenger`.

Do not commit API keys, Firebase configuration, or signing material.

## Upstream and licensing

This repository is a fork of [AyuGram4A](https://github.com/AyuGram/AyuGram4A), which builds on [exteraGram](https://github.com/exteraSquad/exteraGram) and Telegram for Android.

Slyx retains the upstream license and notices. The source is distributed under **GNU General Public License v2.0 (GPL-2.0)**; see [LICENSE](LICENSE). Changes and redistributed builds must comply with the applicable GPL-2.0 source-distribution and notice requirements.

Slyx branding does not imply endorsement by Telegram, AyuGram, or exteraGram.
