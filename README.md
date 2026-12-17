# SosteniaPlus 🌱

Web application that brings together and publicizes the environmental initiatives of ETSISI (the School of Computer Systems Engineering at UPM).

Project for the **Software Process Engineering and Construction** course, developed with Scrum in two sprints and managed with Azure DevOps.

## Features
- Create, read, update and delete six types of resources:
  - Hardware resources
  - Software demonstrators and analyzers
  - Final degree works (Bachelor's theses, Master's theses and PhD dissertations)
  - Activities
  - Videos
  - News
- Sign up and log in. Users can only edit or delete their own content.
- 1 to 5 ratings on any resource, with or without logging in.

## Tech stack
C#, ASP.NET MVC 5 (.NET Framework 4.8.1), Entity Framework 6 (Code First), ASP.NET Identity, SQL Server LocalDB and Bootstrap 5.

## Getting started
**Requirements:** Visual Studio 2022 with the ASP.NET workload and SQL Server LocalDB.

1. Clone the repository and open `WebAppSosteniaPlus/WebAppSosteniaPlus.sln`.
2. Restore the NuGet packages.
3. Create the `WebAppSosteniaPlus/App_Data` folder if it does not exist.
4. Run `Update-Database` in the Package Manager Console.
5. Press `F5` to launch the application in IIS Express.

## Project structure
| Folder | Contents |
|---|---|
| `Models/` | Entities and view models |
| `Controllers/` | Logic for each resource |
| `Views/` | Razor views |
| `Migrations/` | Database migrations |

## Scope
Academic version intended to run locally. Server deployment is not included. The user interface is in Spanish.
