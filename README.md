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
The code is in `Entrega 2/UPMArts`. It requires the `externals-2.0.jar` authentication library in that folder.

```bash
cd "Entrega 2/UPMArts"
mvn compile exec:java -Dexec.mainClass=es.upm.fis202526.App
```

Run the tests:

```bash
mvn test
```

The user interface is in Spanish.

## Project structure
| Folder | Contents |
|---|---|
| `Entrega 1/` | Use cases, analysis class diagram and HTML prototype |
| `Entrega 2/Modelado/` | Analysis, design, component and deployment diagrams |
| `Entrega 2/Pruebas/` | Unit tests, acceptance tests and traceability documents |
| `Entrega 2/UPMArts/` | Source code and tests |
