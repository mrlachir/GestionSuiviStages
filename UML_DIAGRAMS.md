# 📊 UML Diagrams

## **1. CLASS DIAGRAM**

```
┌────────────────────────────────────────────────────────────────────────────────┐
│                         Java Model Classes                                      │
└────────────────────────────────────────────────────────────────────────────────┘

                           ┌──────────────────────┐
                           │    STAGIAIRE         │
                           │    <<Entity>>        │
                           ├──────────────────────┤
                           │ - id: Long          │
                           │ - nom: String       │
                           │ - email: String     │
                           ├──────────────────────┤
                           │ + getters/setters   │
                           │ + toString()        │
                           └──────────────────────┘
                                    △
                                    │
                            1       │       N
                          ┌─────────┘
                          │
         ┌────────────────┴──────────────────┐
         │                                   │
         ▼                                   ▼
┌──────────────────────┐          ┌──────────────────────┐
│    STAGE             │          │   TUTEUR             │
│    <<Entity>>        │          │   <<Entity>>         │
├──────────────────────┤          ├──────────────────────┤
│ - id: Long          │          │ - id: Long          │
│ - dateDebut: Date   │          │ - nom: String       │
│ - dateFin: Date     │          │ - email: String     │
│ - statut: String    │          │ - entreprise: *     │
│ - stagiaire: 1      │◄─────────┤ ├──────────────────────┤
│ - tuteur: 1         │    N  1  │ + getters/setters   │
│ - jalons: List      │          │ + toString()        │
│ - evaluations: List │          └──────────────────────┘
│ - rapports: List    │                   △
├──────────────────────┤                   │
│ + getters/setters   │            1      │       N
│ + calculateAverage()│          ┌────────┘
└────────┬─────────────┘          │
         │                        ▼
    ┌────┴────┬────────┐    ┌──────────────────────┐
    │          │        │    │   ENTREPRISE         │
    │          │        │    │   <<Entity>>         │
    │    1     │    1   │    ├──────────────────────┤
    │          │        │    │ - id: Long          │
    ▼          ▼        ▼    │ - nom: String       │
┌─────────┐┌──────────┐┌──────┐ │ - ville: String     │
│ JALON  ││EVALUATION││RAPPORT││ - tuteurs: List    │
│Entity ││ Entity   ││Entity ││├──────────────────────┤
├───────┤├──────────┤├──────┐│ + getters/setters   │
│- id   ││- id      ││- id  │ + toString()        │
│- titre││- critere ││- url │ └──────────────────────┘
│- date ││- note    ││- date│
│- stage││- poids   ││- stage
└───────┘└──────────┘└──────┘


KEY RELATIONSHIPS:
─────────────────
  • STAGIAIRE (1) ──────── (N) STAGE
    → A student can have many internships
    
  • TUTEUR (1) ──────── (N) STAGE
    → A tutor can supervise many internships
    
  • STAGE (1) ──────── (N) JALON
    → An internship has many milestones
    
  • STAGE (1) ──────── (N) EVALUATION
    → An internship has many evaluations
    
  • STAGE (1) ──────── (N) RAPPORT
    → An internship can have many reports
    
  • ENTREPRISE (1) ──────── (N) TUTEUR
    → A company has many tutors
```

---

## **2. CONTROLLER ARCHITECTURE**

```
┌─────────────────────────────────────────────────────────────────┐
│                     APPLICATION STRUCTURE                        │
└─────────────────────────────────────────────────────────────────┘

                    ┌──────────────────────┐
                    │  LAUNCHER.java       │
                    │  (Entry Point)       │
                    └──────────┬───────────┘
                               │ main(String[] args)
                               ▼
                    ┌──────────────────────┐
                    │  MAIN.java           │
                    │  extends Application │
                    │  (JavaFX App)        │
                    └──────────┬───────────┘
                               │ load MainView.fxml
                               ▼
        ┌──────────────────────────────────────────┐
        │         MAINVIEW.fxml                    │
        │  (UI Layout - Sidebar + Content Area)    │
        └──────┬───────────────────────────────────┘
               │
               ├─────────────► MainController
               │
               ├── Button: 🏠 Accueil ────────────► showHome()
               │
               ├── Button: 🎓 Stagiaires ─────────┐
               │                                  │
               ├── Button: 🏢 Entreprises        │
               │                                  ├──► Opens FXML Views
               ├── Button: 👨‍🏫 Tuteurs             │
               │                                  │
               └── Button: 📝 Créer Stage ────────┘


CONTROLLERS (Handle User Actions):
────────────────────────────────────

MainController
├─ showHome() → Displays dashboard
├─ openStagiaires() → StagiaireForm.fxml + StagiaireController
├─ openEntreprises() → EntrepriseForm.fxml + EntrepriseController
├─ openTuteurs() → TuteurForm.fxml + TuteurController
└─ openStages() → StageForm.fxml + StageController

StagiaireController
├─ initialize() → Initialize form
└─ handleSave() → Save student to database

StageController
├─ initialize() → Load students and tutors
├─ loadData() → Get data from database
└─ handleSave() → Create internship

EntrepriseController
├─ initialize() → Initialize form
└─ handleSave() → Save company to database

TuteurController
├─ initialize() → Load companies
├─ loadEntreprises() → Get companies from database
└─ handleSave() → Save tutor to database
```

---

## **3. USE CASE DIAGRAM**

```
                              ╔═══════════════════════════════════════╗
                              ║     Gestion de Suivi des Stages      ║
                              ║  (Internship Management System)       ║
                              ╚═══════════════════════════════════════╝
                                          
                                          
   ┌─────────────────────────────────────────────────────────────┐
   │                                                             │
   │                                                             │
   │        ┌────────────────┐                                  │
   │        │    ADMIN USER  │                                  │
   │        │  (Administrator)                                  │
   │        └────────┬────────┘                                 │
   │                 │                                          │
   │    ┌────────────┼────────────┐                             │
   │    │            │            │                             │
   │    ▼            ▼            ▼                             │
   │ ╭────────────────────────────────────╮                    │
   │ │  UC1: Manage Students              │                    │
   │ │  ├─ Add Student                    │                    │
   │ │  ├─ View Student List              │                    │
   │ │  └─ Delete Student                 │                    │
   │ ╰────────────────────────────────────╯                    │
   │          │                                                 │
   │          │ (Stagiaire)                                    │
   │          ▼                                                 │
   │    ┌───────────────────┐                                  │
   │    │   STAGIAIRE DB    │                                  │
   │    │    (Database)     │                                  │
   │    └───────────────────┘                                  │
   │                                                            │
   │ ╭────────────────────────────────────╮                    │
   │ │  UC2: Manage Companies             │                    │
   │ │  ├─ Add Company                    │                    │
   │ │  ├─ View Company List              │                    │
   │ │  └─ Delete Company                 │                    │
   │ ╰────────────────────────────────────╯                    │
   │          │                                                 │
   │          │ (Entreprise)                                   │
   │          ▼                                                 │
   │    ┌───────────────────┐                                  │
   │    │   ENTREPRISE DB   │                                  │
   │    │    (Database)     │                                  │
   │    └───────────────────┘                                  │
   │                                                            │
   │ ╭────────────────────────────────────╮                    │
   │ │  UC3: Manage Tutors                │                    │
   │ │  ├─ Add Tutor                      │                    │
   │ │  ├─ Assign to Company              │                    │
   │ │  └─ View Tutors                    │                    │
   │ ╰────────────────────────────────────╯                    │
   │          │                                                 │
   │          │ (Tuteur)                                       │
   │          ▼                                                 │
   │    ┌───────────────────┐                                  │
   │    │   TUTEUR DB       │                                  │
   │    │    (Database)     │                                  │
   │    └───────────────────┘                                  │
   │                                                            │
   │ ╭────────────────────────────────────╮                    │
   │ │  UC4: Create Internship            │                    │
   │ │  ├─ Select Student                 │                    │
   │ │  ├─ Select Tutor                   │                    │
   │ │  ├─ Set Start/End Dates            │                    │
   │ │  └─ Save to Database               │                    │
   │ ╰────────────────────────────────────╯                    │
   │          │                                                 │
   │          │ (Stage)                                        │
   │          ▼                                                 │
   │    ┌───────────────────┐                                  │
   │    │   STAGE DB        │                                  │
   │    │    (Database)     │                                  │
   │    └───────────────────┘                                  │
   │                                                            │
   │ ╭────────────────────────────────────╮                    │
   │ │  UC5: Track Internship Progress    │                    │
   │ │  ├─ Add Milestones                 │                    │
   │ │  ├─ Add Evaluations                │                    │
   │ │  ├─ Submit Reports                 │                    │
   │ │  └─ View Details                   │                    │
   │ ╰────────────────────────────────────╯                    │
   │       │        │        │                                  │
   │       ▼        ▼        ▼                                  │
   │   ┌────┐  ┌──────┐  ┌────────┐                           │
   │   │JALON│ │EVAL   │ │RAPPORT │ (Database tables)        │
   │   └────┘  └──────┘  └────────┘                           │
   │                                                            │
   │ ╭────────────────────────────────────╮                    │
   │ │  UC6: View Dashboard               │                    │
   │ │  ├─ Search Internships             │                    │
   │ │  ├─ Filter by Status               │                    │
   │ │  ├─ View Statistics                │                    │
   │ │  └─ View Charts                    │                    │
   │ ╰────────────────────────────────────╯                    │
   │                                                            │
   │ ╭────────────────────────────────────╮                    │
   │ │  UC7: Generate PDF Convention      │                    │
   │ │  ├─ Select Internship              │                    │
   │ │  └─ Generate Convention Document   │                    │
   │ ╰────────────────────────────────────╯                    │
   │          │                                                 │
   │          ▼                                                 │
   │    ┌───────────────────┐                                  │
   │    │   PDF File        │                                  │
   │    │   (Generated)     │                                  │
   │    └───────────────────┘                                  │
   │                                                             │
   └─────────────────────────────────────────────────────────────┘


USE CASES SUMMARY:
──────────────────

UC1: Manage Students
    Actor: Admin User
    Steps:
      1. User clicks "Stagiaires"
      2. User fills name and email
      3. System validates and saves to database
    Result: Student is registered

UC2: Manage Companies
    Actor: Admin User
    Steps:
      1. User clicks "Entreprises"
      2. User fills name and city
      3. System validates and saves
    Result: Company is registered

UC3: Manage Tutors
    Actor: Admin User
    Steps:
      1. User clicks "Tuteurs"
      2. User selects company
      3. User fills name and email
      4. System saves tutor
    Result: Tutor is assigned to company

UC4: Create Internship
    Actor: Admin User
    Steps:
      1. User clicks "Créer Stage"
      2. User selects student
      3. User selects tutor
      4. User sets start and end dates
      5. System saves internship
    Result: Internship record created

UC5: Track Internship Progress
    Actor: Admin User
    Steps:
      1. User opens stage details
      2. User can add milestones
      3. User can add evaluations
      4. User can submit reports
    Result: Internship details updated

UC6: View Dashboard
    Actor: Admin User
    Steps:
      1. User clicks "Accueil"
      2. System displays all internships in table
      3. User can search by name/company
      4. User can filter by status
      5. User can view statistics and charts
    Result: User gets overview of all internships

UC7: Generate PDF Convention
    Actor: Admin User
    Steps:
      1. User selects an internship
      2. User clicks "Generate Convention"
      3. System creates PDF with all details
    Result: PDF file is generated
```

---

## **4. SEQUENCE DIAGRAM - Creating a New Internship**

```
┌─────────────┐   ┌──────────────┐   ┌────────────────────┐   ┌──────────┐
│   ADMIN     │   │  UI (JavaFX) │   │ StageController    │   │ Database │
│    USER     │   │   (FXML)     │   │ + Hibernate        │   │ (MySQL)  │
└──────┬──────┘   └──────┬───────┘   └─────────┬──────────┘   └────┬─────┘
       │                 │                      │                   │
       │ 1. Clicks "Créer│                      │                   │
       │    Stage"       │                      │                   │
       ├────────────────►│                      │                   │
       │                 │                      │                   │
       │ 2. Form displayed                      │                   │
       │◄─────────────────│                      │                   │
       │                 │                      │                   │
       │ 3. Fills form   │                      │                   │
       │ & clicks Save   │                      │                   │
       ├────────────────►│                      │                   │
       │                 │ 4. handleSave()      │                   │
       │                 ├─────────────────────►│                   │
       │                 │                      │                   │
       │                 │ 5. Validates input   │                   │
       │                 │◄──────────────────────│                   │
       │                 │                      │                   │
       │                 │ 6. getStudent() ────────────────────────►│
       │                 │    getTutor()        │                   │
       │                 │                      │    Returns data   │
       │                 │◄─────────────────────────────────────────│
       │                 │                      │                   │
       │                 │ 7. Creates Stage object                  │
       │                 │ & persists to DB ───────────────────────►│
       │                 │                      │                   │
       │                 │                      │    Saves to DB    │
       │                 │                      │    Generates SQL  │
       │                 │                      │    INSERT         │
       │                 │◄─────────────────────────────────────────│
       │                 │                      │                   │
       │ 8. Success msg  │ 9. Returns OK        │                   │
       │◄─────────────────────────────────────────│                   │
       │                 │                      │                   │
       │                 │ 10. Clear form       │                   │
       │◄─────────────────│                      │                   │
       │                 │                      │                   │


FLOW DETAILS:
─────────────
1. User clicks "Créer Stage" button in sidebar
2. MainController calls openStages()
3. StageForm.fxml is loaded by FXMLLoader
4. StageController is instantiated
5. StageController.initialize() loads students and tutors from database
6. ComboBoxes are populated with data
7. User fills form (selects student, tutor, dates)
8. User clicks "Save" button
9. StageController.handleSave() is triggered
10. Validates that all required fields are filled
11. Creates new Stage object with form data
12. Uses Hibernate Session to persist object to MySQL
13. Hibernate generates SQL INSERT statement
14. MySQL stores the data
15. Success message displayed to user
16. Form is cleared for next entry
```

---

## **5. DATA FLOW DIAGRAM**

```
┌─────────────────────────────────────────────────────────────────────────┐
│                         DATA FLOW IN THE SYSTEM                         │
└─────────────────────────────────────────────────────────────────────────┘


EXTERNAL DATA SOURCES:
──────────────────────

┌──────────────┐     ┌──────────────┐     ┌──────────────┐
│    USER      │     │ HIBERNATE    │     │   MYSQL      │
│   INPUT      │     │   CONFIG     │     │   DATABASE   │
└──────┬───────┘     └──────┬───────┘     └──────┬───────┘
       │                    │                     │
       │ (Forms, buttons)   │ (DB mapping)        │ (Tables)
       ▼                    ▼                     ▼
    ┌─────────────────────────────────────────────────────┐
    │           MAIN APPLICATION (Java)                   │
    │                                                     │
    │  ┌──────────────────────────────────────────────┐   │
    │  │  CONTROLLERS (Handle User Actions)           │   │
    │  │  ├─ MainController                           │   │
    │  │  ├─ StagiaireController                      │   │
    │  │  ├─ StageController                          │   │
    │  │  ├─ EntrepriseController                     │   │
    │  │  └─ TuteurController                         │   │
    │  └──────────────────────────────────────────────┘   │
    │            │                              ▲          │
    │            │ (Save/Update)                │(Read)    │
    │            ▼                              │          │
    │  ┌──────────────────────────────────────────────┐   │
    │  │  HIBERNATE (ORM Framework)                  │   │
    │  │  └─ Converts Java objects to SQL            │   │
    │  └──────────────────────────────────────────────┘   │
    │            │                              ▲          │
    │            │ (SQL Queries)                │(Results) │
    │            ▼                              │          │
    │  ┌──────────────────────────────────────────────┐   │
    │  │  MODEL CLASSES (Entity Objects)             │   │
    │  │  ├─ Stagiaire                               │   │
    │  │  ├─ Entreprise                              │   │
    │  │  ├─ Tuteur                                  │   │
    │  │  ├─ Stage                                   │   │
    │  │  ├─ Jalon                                   │   │
    │  │  ├─ Evaluation                              │   │
    │  │  └─ Rapport                                 │   │
    │  └──────────────────────────────────────────────┘   │
    │            │                              ▲          │
    │            │ (Hibernate ORM)             │          │
    │            ▼                              │          │
    │  ┌──────────────────────────────────────────────┐   │
    │  │  JAVAFX UI (User Interface)                 │   │
    │  │  ├─ MainView.fxml                           │   │
    │  │  ├─ StagiaireForm.fxml                      │   │
    │  │  ├─ StageForm.fxml                          │   │
    │  │  ├─ EntrepriseForm.fxml                     │   │
    │  │  ├─ TuteurForm.fxml                         │   │
    │  │  └─ style.css (Styling)                     │   │
    │  └──────────────────────────────────────────────┘   │
    │            │                              ▲          │
    │            │ (Displays data)              │(Input)   │
    └────────────┼──────────────────────────────┼──────────┘
                 │                              │
                 ▼                              │
            ┌────────────┐                      │
            │ USER SEES  │◄─────────────────────┘
            │  RESULTS   │
            │  ON SCREEN │
            └────────────┘


EXAMPLE DATA FLOW - Creating a Student:
─────────────────────────────────────────

User Input:
  Name: "Ali Salalem"
  Email: "ali@student.ma"
           │
           ▼
StagiaireController.handleSave()
  • Reads txtNom.getText() → "Ali Salalem"
  • Reads txtEmail.getText() → "ali@student.ma"
  • Validates (not empty)
           │
           ▼
Creates Java Object:
  Stagiaire s = new Stagiaire("Ali Salalem", "ali@student.ma")
           │
           ▼
Hibernate Mapping:
  @Entity @Table(name="stagiaire")
  public class Stagiaire {
    @Id @GeneratedValue
    private Long id;
    @Column(nullable=false)
    private String nom;
    @Column(unique=true)
    private String email;
  }
           │
           ▼
Generates SQL:
  INSERT INTO stagiaire (nom, email) VALUES ('Ali Salalem', 'ali@student.ma')
           │
           ▼
MySQL Database:
  Table: stagiaire
  ┌────┬──────────────┬──────────────────┐
  │ id │ nom          │ email            │
  ├────┼──────────────┼──────────────────┤
  │ 1  │ Ali Salalem  │ ali@student.ma   │
  └────┴──────────────┴──────────────────┘
           │
           ▼
Success Message Back to UI:
  lblStatus.setText("Succès ! Stagiaire enregistré.")
  lblStatus.setStyle("-fx-text-fill: green;")
           │
           ▼
User sees GREEN success message on screen
```

---
