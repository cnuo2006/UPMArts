# UPM Arts

Java console application for managing users and artistic preferences (music, painting and theater) in the UPM community. Includes the project's models and testing documents.

## Implementation scope
Due to time constraints, **only the user management module has been implemented in code** (including artistic preferences).

The design diagram (`Entrega 2/Modelado/Diagramas/Diseño/`) covers the whole system:

| Module | Modeled | Implemented |
|---|:---:|:---:|
| Users and artistic preferences | ✅ | ✅ |
| Cultural associations | ✅ | ❌ |
| Spaces, equipment and bookings | ✅ | ❌ |
| Activities (courses, sessions and enrollments) | ✅ | ❌ |

## Features
- Registration for external participants and UPM members, the latter using UPM authentication.
- Log in, and view, edit or delete your profile.
- Management of artistic preferences.
- Administrator tools: add and remove instructors, remove participants and act on behalf of both.
- Passwords hashed with BCrypt and data stored in text files.

- ## Diagrams
![User management use cases](Entrega%201/Modelado/Diagramas/Casos_de_Uso/CU_GestionUsuarios.png)

[Full design diagram](Entrega%202/Modelado/Diagramas/Diseño/Diagrama_De_Disennio.jpg)

## Tech stack
Java 8, Maven, JUnit 4, jBCrypt and UML (StarUML).

## Getting started
These steps are for Windows and PowerShell.

### 1. Install the JDK
```powershell
winget install EclipseAdoptium.Temurin.17.JDK
```

Close PowerShell, open it again and check it:

```powershell
java -version
```

### 2. Install Maven
Maven is the tool that downloads the dependencies, compiles the project and runs the tests.

1. Download the **Binary zip archive** from [maven.apache.org/download.cgi](https://maven.apache.org/download.cgi).
2. Extract it to `C:\maven`. You should get a folder such as `C:\maven\apache-maven-X.Y.Z`.
3. Search Windows for **Edit the system environment variables** and click **Environment Variables**.
4. Under **User variables**, select `Path`, click **Edit** > **New** and add `C:\maven\apache-maven-X.Y.Z\bin` (use your version number).
5. Accept all the windows, open a new PowerShell and check it:

   ```powershell
   mvn -version
   ```

### 3. Run the application
Clone the repository and go to the folder that contains `pom.xml`:

```powershell
git clone https://github.com/YOUR_USER/YOUR_REPO.git
cd "YOUR_REPO/Entrega 2/UPMArts"
```

Compile and run (the first time needs an internet connection to download dependencies):

```powershell
mvn compile exec:java "-Dexec.mainClass=es.upm.fis202526.App"
```

The UPM authentication library (`externals-2.0.jar`) is already in that folder.

Default administrator account: `admin@upmarts.com` / `Admin1234567`.

### 4. Run the tests
From the same folder:

```powershell
mvn test
```

### Alternative: IntelliJ IDEA
Open `Entrega 2/UPMArts/pom.xml` as a project, select a JDK in **File > Project Structure**, and run `App.java`. There is no need to install Maven separately.
## Project structure
| Folder | Contents |
|---|---|
| `Entrega 1/` | Use cases, analysis class diagram and HTML prototype |
| `Entrega 2/Modelado/` | Analysis, design, component and deployment diagrams |
| `Entrega 2/Pruebas/` | Unit tests, acceptance tests and traceability documents |
| `Entrega 2/UPMArts/` | Source code and tests |
