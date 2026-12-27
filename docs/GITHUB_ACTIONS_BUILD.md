# Building Slyx with GitHub Actions

The repository includes a manual Android build workflow at **Actions → Slyx Android build → Run workflow**.

## Required repository secrets

Open **Settings → Secrets and variables → Actions** in this repository and add:

| Secret | Value |
| --- | --- |
| `TELEGRAM_APP_ID` | Numeric API ID created at https://my.telegram.org/apps |
| `TELEGRAM_APP_HASH` | API hash from the same Telegram application |
| `GOOGLE_MAPS_API_KEY` | A Google Maps Android API key for the Slyx package |
| `GOOGLE_SERVICES_JSON` | Full contents of a Firebase `google-services.json` file |

The Firebase project must contain an Android app whose package name is exactly `com.slyx.messenger`. Do not reuse the upstream AyuGram Firebase file or API credentials.

The workflow writes `API_KEYS` and `TMessagesProj/google-services.json` only on the temporary GitHub Actions runner. These files are ignored by Git and are not committed.

## Run the build

1. Add all four secrets.
2. Open the **Actions** tab.
3. Select **Slyx Android build**.
4. Tap **Run workflow**, choose branch `rewrite`, and confirm.
5. When the run succeeds, open its summary and download the `slyx-test-apk` artifact.

## Signing status

For CI testing, the APK is temporarily signed with the Android debug key generated on the runner. This avoids using AyuGram's private signing key. It is suitable for initial installation/testing only: a later build may have a different signature and may not update an already installed copy. Before public distribution, configure a dedicated Slyx release keystore and keep it in GitHub Actions secrets.

## Important

A successful CI build confirms compilation and packages a test APK. It does not mean Telegram API credentials, Firebase push notifications, Maps, or every runtime feature have been independently tested. Never commit API keys, Firebase configuration, or signing files.
