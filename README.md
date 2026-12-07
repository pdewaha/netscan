# Netscan (1999)

> **Status: Obsolete / Historical Archive (1998–1999)**  
> This project was originally written in **1998–1999** and is published strictly for **historical and educational purposes**. It is unmaintained, uses legacy C++ and POSIX idioms from that era, and is not intended for production or unauthorized network scanning.

**Netscan** was a two-part client/server network discovery and pluggable probe/event runner from the dial-up era:
- **Backend (`backend/`)**: A Linux C++ daemon that could run on a remote host, scan IP ranges, inspect services, and trigger configurable shell-based event scripts (`eventshells/`).
- **Frontend (`frontend/src/Netscan/`)**: A Java AWT/Swing GUI client (originally built in 1998–1999 with IBM VisualAge for Java and early Swing `com.sun.java.swing`) used to steer the backend over TCP and view discovery maps, host details, and scheduled events. *(Recovered via CFR decompilation from the original 1999 `.class` bytecode.)*

---

## Architecture & Configuration

The backend exposes two TCP channels configured at compile time in [`backend/sources/include/cookies.h`](backend/sources/include/cookies.h):

| Setting | Default | Description |
| --- | --- | --- |
| `CPORT` | `666` | Command/control TCP port |
| `DPORT` | `999` | Data transfer TCP port |
| `PASSWORD` | `"LOCKED"` | Plaintext control-channel password *(change before compiling if experimenting locally)* |
| `LOGFILENAME` | `"netscan.log"` | Daemon log file |
| `MAXEVENTSRUNNING` | `20` | Maximum concurrent scheduled event scripts |

Event definitions and shell script templates live in:
- [`backend/docs/examples/events.dat.example`](backend/docs/examples/events.dat.example) — human-readable event descriptions
- [`backend/docs/examples/eventshell.example`](backend/docs/examples/eventshell.example) — template shell script invoked with target IP `$1`

---

## Building & Running (Linux)

> Note: Written for late-1990s `g++` on Linux; modern compilers may require minor C++ header/standard compatibility fixes.

1. Review and adjust ports/password in `backend/sources/include/cookies.h`.
2. Build and install example event templates:
   ```bash
   cd backend
   sh ./make
   ```
   Or compile directly:
   ```bash
   cd backend/sources
   make
   ```
3. Run the compiled `backend/netscan` daemon on a test machine (note that ports `< 1024` require elevated privileges on Linux unless changed in `cookies.h`).
4. Connect to the control port (`CPORT`), authenticate with `PASSWORD`, and issue protocol commands defined in [`backend/sources/include/commands.h`](backend/sources/include/commands.h) (e.g. `PING`, `SCAN`, `STARTSCAN`, `ABORT`, `DATACHANNEL`, `TRANSMITHOST`, `POSSIBLEEVENTS?`, `MOUNTEVENT`, `HALT`, `CIAO`).

---

## Disclaimer

This repository is provided **as-is** for historical and educational study only. Only ever run network scanning tools against networks and hosts you own or have explicit permission to test.

---

## Contact

Questions or historical curiosity: **patric@tauworks.org**
