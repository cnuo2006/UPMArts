# UPM Arts

Java console application for managing users and artistic preferences (music, painting and theater) in the UPM community. Includes the project's models and testing documents.

## Features
- Registration for external participants and UPM members, the latter using UPM authentication.
- Log in, and view, edit or delete your profile.
- Management of artistic preferences.
- Administrator tools: add and remove instructors, remove participants and act on behalf of both.
- Passwords hashed with BCrypt and data stored in text files.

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
