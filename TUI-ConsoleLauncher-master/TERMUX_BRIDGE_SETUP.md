# T-UI ELITE — Termux bridge setup

1. Install Termux from a trusted source (F-Droid or the official Termux GitHub releases). Keep Termux and its add-ons from the same source.
2. Open Termux once, then open Termux Settings and enable **Allow external apps**.
3. Android Settings → Apps → T-UI ELITE → Permissions: allow the Termux RUN_COMMAND permission if Android presents it.
4. Return to T-UI. Type ordinary Linux commands directly, for example `python --version`, `git --version`, `pwd`, `ls`, `pkg list-installed`.
5. Native T-UI commands retain precedence. If T-UI does not recognize a command, it is sent to Termux.

The bridge uses Termux's `com.termux.RUN_COMMAND` service and does not launch the Termux activity. Termux must be installed and its external-command setting enabled. Android/Termux versions can differ; if a command is rejected, check the Termux notification/log and ensure both apps come from compatible sources.

Security: unknown commands are executed with Termux's own user privileges. Commands such as `rm`, `mv`, `chmod`, package installation, network tools and scripts can change Termux's files or consume data. Review commands before running them. This does not grant Android root access.
