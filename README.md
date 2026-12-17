<h1 align="center">NETWORK PROGRAMMING LAB</h1>

<p align="center">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Java%20Sockets-007396?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java Sockets">
  <img src="https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white" alt="Git">
  <img src="https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub">
  <img src="https://img.shields.io/badge/PowerShell-5391FE?style=for-the-badge&logo=powershell&logoColor=white" alt="PowerShell">
  <img src="https://img.shields.io/badge/VS%20Code-007ACC?style=for-the-badge&logo=visualstudiocode&logoColor=white" alt="VS Code">
</p>

Java lab programs covering networking concepts: InetAddress, URL/URI, HTTP, URL connections, TCP/UDP sockets, SSL/TLS, NIO, IP multicast, and RMI.

---

## Installation & Verification

### 1. Install Java (JDK 17 or later)

**Windows** (PowerShell):
```powershell
winget install EclipseAdoptium.Temurin.21.JDK
```
Or download a JDK from [Oracle](https://www.oracle.com/java/technologies/downloads/) / [Adoptium](https://adoptium.net/), run the installer, and tick **"Set JAVA_HOME variable"** and **"Add to PATH"**.

**Linux (Debian/Ubuntu):**
```bash
sudo apt update
sudo apt install default-jdk
```

**macOS (Homebrew):**
```bash
brew install openjdk
```

### 2. Verify installation before running anything

```bash
java -version
javac -version
```

Both commands must print a version and must match (e.g. `javac 21.0.x`). If `javac` is not found, you have a JRE only or `PATH` is not set — install a full JDK and reopen the terminal. On Windows also check:
```powershell
echo $env:JAVA_HOME
```

---

## Compile & Run Guidelines

All programs use the default package, so **always compile and run from inside the chapter folder**. Compile with `javac` first — do not run `.java` files directly with `java`.

### Single program (Chapters 2–6, 9)

```bash
cd Chapter_2_LAB_InetAddress
javac Question1.java
java Question1
```

If a class depends on other classes in the folder, compile all of them at once:
```bash
javac *.java
java ClassName
```

### Server / client programs (Chapters 7, 8, 10, 11, 12)

Compile once, then open **two terminals** in the same folder and run server and client separately.

| Chapter | Compile | Terminal 1 (server/receiver) | Terminal 2 (client/sender) |
|---------|---------|------------------------------|----------------------------|
| 7 | `cd QuestionN && javac *.java` | `java QuestionN` | `java ClientN` |
| 8 – Q1 | `cd Question1 && javac *.java` | `java TufohssServer` | `java TufohssClient` |
| 8 – Q2 | `cd Question2 && javac *.java` | `java SecureServer` | `java SecureClient` |
| 10 | `javac *.java` | `java UDPServer` | `java UDPClient` |
| 11 | `javac *.java` | `java VerifyMulticastReceiver` | `java MulticastSenderTest` |
| 12 (RMI) | `javac *.java` | `java Server` | `java Client` |

Notes:
- **Chapter 7**: `Question1`–`Question5` each have their own client class (`Client1`–`Client5`).
- **Chapter 8**: SSL programs load keystore/certificate files from the current folder (`jnp4e.keys`, `clientstore.keys`, `rc.certificate`). These files are **excluded from Git** and must exist locally in `Question1/` and `Question2/` before running. `TufohssClient` connects to an external host (`fohss.tu.edu.np:443`), so it needs internet access; `SecureServer`/`SecureClient` use localhost port `1422`.
- **Chapter 11**: multicast group `224.0.0.3:8888` — start the receiver first.
- **Chapter 12**: `Server` creates its own RMI registry on port `1888`; start it before running `Client`. No `rmic` step is needed on modern Java.

---

## Folder Structure

```
Network-Programming-assignment/
├── Chapter_2_LAB_InetAddress/         # InetAddress programs (Question1–Question13) + Questions.txt
├── Chapter_3_LAB_URL_URI/             # URL & URI handling (Question1–Question8)
├── Chapter_4_LAB_HTTP/                # HTTP requests/responses (Question1–Question3)
├── Chapter_5_LAB_URL_Connections/     # URLConnection / HttpURLConnection (Question1–Question6)
├── Chapter_6_LAB_Sockets_For_Client/  # TCP client sockets (Question1–Question5)
├── Chapter_7_Sockets_For_Server/      # TCP servers + clients, one folder per question
│   ├── Question1/                     # Question1.java, Client1.java
│   ├── Question2/                     # Question2.java, Client2.java
│   ├── Question3/                     # Question3.java, Client3.java
│   ├── Question4/                     # Question4.java, Client4.java
│   └── Question5/                     # Question5.java, Client5.java
├── Chapter_8_Secure_Sockets/          # SSL/TLS sockets
│   ├── Question1/                     # TufohssServer.java, TufohssClient.java
│   └── Question2/                     # SecureServer.java, SecureClient.java
├── Chapter_9_Non_Blocking_IO/         # NIO demos (BufferConceptsDemo, DataConversion, OptionSupport)
├── Chapter_10_UDP/                    # UDPServer.java, UDPClient.java
├── Chapter_11_IP_Multicast/           # MulticastSenderTest.java, VerifyMulticastReceiver.java
├── Chapter_12_RMI/                    # Rem.java, Rem_impt.java, Server.java, Client.java
├── .gitignore
└── README.md
```

Each chapter may also contain an `OUTPUT/` folder with screenshots and local notes.

**Local-only / ignored files (not on GitHub):**
- `OUTPUT/` screenshots (`*.png`)
- `*.class` compiled files
- `*.docx`, `*.pdf`, `downloaded.html`
- `*.keys` keystores and `*.certificate` certificates (Chapter 8)
