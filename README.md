# Pocket App Factory

A phone-first Android app factory foundation for the Nothing Phone 4a.

## Current stage
- Native Android app using Kotlin and Jetpack Compose.
- Project idea entry screen.
- GitHub Actions workflow to compile and upload a debug APK.
- AI code generation and cloud deployment are planned next; they are not connected yet.

## Build
The GitHub Actions workflow runs on pushes to `main` or manually from the Actions tab. It builds a debug APK and uploads it as an artifact.

## Security
Do not put AI provider keys or personal access tokens in the Android app or repository. Future AI calls should go through a secured backend.
