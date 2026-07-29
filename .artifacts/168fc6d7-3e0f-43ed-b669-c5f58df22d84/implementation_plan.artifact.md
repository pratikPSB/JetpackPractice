# Implementation Plan - Fix ActivityNotFoundException

The application crashes with `android.content.ActivityNotFoundException` when trying to open a repository URL. This is because it's using the `git://` scheme which doesn't have a default handler on most devices.

## Proposed Changes

### [Component: UI]

#### [MODIFY] [UserReposScreen.kt](file:///Users/pratikbharad/PSB/Projects/02_downloads/JetpackPractice/app/src/main/java/com/psb/jetpack/practice/features/userRepos/UserReposScreen.kt)
- Switch from `repo.gitUrl` to `repo.htmlUrl` to use a standard web browser URL.
- Wrap `context.startActivity(intent)` in a `try-catch` block to handle `ActivityNotFoundException` gracefully.
- Show a Toast message if no application is found to handle the intent.

## Verification Plan

### Manual Verification
- Deploy the app and navigate to the User Repositories screen.
- Click on a repository item.
- Verify that it opens in a web browser instead of crashing.
- (Optional) If possible, test on a device/emulator without a browser to see the error Toast.
