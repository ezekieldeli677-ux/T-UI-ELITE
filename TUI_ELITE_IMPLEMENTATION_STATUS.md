# T-UI ELITE development build — implementation status

## Added in this source package

- First-launch local profile setup (first name, last name, password and PIN).
- Local password/PIN verification on subsequent launches, with guest entry. Credentials are stored as derived hashes in app-private preferences.
- `profile status` and `profile logout` commands.
- Direct Termux RUN_COMMAND bridge: T-UI submits shell commands to Termux and receives output asynchronously; it does not open the Termux activity.
- Unknown command names are forwarded to Termux after T-UI's native command lookup, preserving native T-UI command precedence.
- Additional `sysinfo`, `battery`, `storage` and `updates` commands from the additive patch.
- GitHub Actions workflow to build a debug APK.
- Debug builds no longer depend on a private release keystore.

## Required external setup / limitations

- Termux must be installed from a compatible trusted distribution. In Termux, enable **Allow external apps**. Android may also ask the user to grant `com.termux.permission.RUN_COMMAND`. The bridge is not root and only has Termux's permissions.
- Guest mode now requires a selection of exactly four installed applications and enforces that allowlist for launcher launches and `apps -frc`; Termux shell execution is disabled during guest sessions. This remains an in-launcher restriction, not a system-wide kiosk boundary.
- Google OAuth is not wired in this source build. It requires a Google Cloud project, an OAuth client ID matching the app package/signing certificate, and a deliberate choice of Google API scopes. No Gmail password should ever be requested or stored by T-UI.
- The local profile screen is a basic functional first-run gate; profile recovery, account switching UI and brute-force throttling still need hardening before public distribution.
- No APK build or Android device test has been completed in this environment. Use the included GitHub Actions workflow to compile, then test on a real device.

## Preservation

This package starts from the user's original `TUI-ConsoleLauncher-master.zip`. Original command source files are retained; additions are additive. Existing native T-UI commands take precedence over Termux passthrough.

## Mode invité – restriction à quatre applications (mise à jour)
- À la première entrée en mode invité, T-UI ELITE affiche le sélecteur des applications installées et impose une sélection de quatre applications exactement.
- La liste blanche est mémorisée localement et réutilisée lors des prochaines sessions invité.
- Le lancement normal depuis le launcher et le sous-ordre `apps -frc` vérifient la liste blanche au point de lancement.
- Les commandes envoyées à Termux sont bloquées pendant une session invité afin de ne pas offrir un accès shell permettant de contourner la restriction.
- Limite importante : il s'agit d'une restriction dans T-UI ELITE, pas d'un mode kiosque Android. L'utilisateur peut encore quitter le launcher et utiliser les autres applications par les mécanismes Android habituels. Un véritable verrouillage global nécessite un déploiement en mode propriétaire de l'appareil (Device Owner) et Lock Task.
