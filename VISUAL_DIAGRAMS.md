# 🎨 Visual Diagrams & Architecture Explanations

## **1. COMPLETE APPLICATION FLOW DIAGRAM**

```
┌──────────────────────────────────────────────────────────────────────────────┐
│                          APPLICATION LAUNCH                                  │
└─────────────────────────────────┬──────────────────────────────────────────────┘
                                  │
                    ┌─────────────▼─────────────┐
                    │   Launcher.java           │
                    │   (main() method)         │
                    └─────────────┬─────────────┘
                                  │
                    ┌─────────────▼─────────────┐
                    │   Main.java               │
                    │   extends Application     │
                    │   (JavaFX start)          │
                    └─────────────┬─────────────┘
                                  │
                    ┌─────────────▼──────────────────────────┐
                    │   Load MainView.fxml                   │
                    │   ┌──────────────────────────────────┐ │
                    │   │ SIDEBAR (Left)                   │ │
                    │   │ ┌────────────────────────────┐   │ │
                    │   │ │ 🏠 Accueil (Home)          │   │ │
                    │   │ │ 🎓 Stagiaires (Students)   │   │ │
                    │   │ │ 🏢 Entreprises (Companies) │   │ │
                    │   │ │ 👨‍🏫 Tuteurs (Supervisors)    │   │ │
                    │   │ │ 📝 Créer Stage (Create)    │   │ │
                    │   │ └────────────────────────────┘   │ │
                    │   │                                  │ │
                    │   │ CONTENT AREA (Center)            │ │
                    │   │ ┌────────────────────────────┐   │ │
                    │   │ │ Dynamic content            │   │ │
                    │   │ │ (Changes based on button)  │   │ │
                    │   │ └────────────────────────────┘   │ │
                    │   └──────────────────────────────────┘ │
                    └──────────────┬───────────────────────────┘
                                   │
                    ┌──────────────▼──────────────┐
                    │   MainController            │
                    │   initialize()              │
                    │   └─ showHome()             │
                    └──────────────┬──────────────┘
                                   │
        ┌──────────────────────────┼──────────────────────────┐
        │                          │                          │
        ▼                          ▼                          ▼
┌──────────────────┐      ┌──────────────────┐      ┌──────────────────┐
│  showHome()      │      │openStagiaires()  │      │openEntreprises() │
│  Dashboard       │      │Student Form      │      │Company Form      │
└────────┬─────────┘      └────────┬─────────┘      └────────┬─────────┘
         │                         │                         │
         ▼                         ▼                         ▼
    ┌─────────┐          ┌──────────────────┐      ┌──────────────────┐
    │ Query   │          │StagiaireForm.fxml│      │EntrepriseForm.   │
    │ database│          └────────┬─────────┘      │fxml              │
    │(all     │                   │                └────────┬─────────┘
    │stages)  │                   ▼                         │
    └────┬────┘          ┌──────────────────┐               │
         │               │StagiaireController               │
         │               │ • handleSave()   │               │
         │               │ • Validate       │               │
         │               │ • Save to DB     │               │
         │               └────────┬─────────┘               │
         │                        │                         │
         │        ┌───────────────┼───────────────┐         │
         │        │               │               │         │
         │        ▼               ▼               ▼         ▼
         │   ┌─────────┐   ┌──────────┐   ┌─────────┐┌──────────┐
         │   │Hibernate│   │   SQL    │   │ MySQL   ││Hibernate│
         │   │(ORM)    │──►│INSERT    │──►│Execute  ││returns  │
         │   └─────────┘   └──────────┘   │success  ││success  │
         │                                │         ││         │
         │                                └─────────┘└────┬────┘
         │                                                │
         │                                                ▼
         │                                        ┌─────────────┐
         │                                        │ Display OK  │
         │                                        │ message     │
         │                                        │ Clear form  │
         │                                        └─────────────┘
         │
         ▼
    ┌─────────────────────────┐
    │ Display Dashboard:      │
    │ ┌────────────────────┐  │
    │ │ Table of all       │  │
    │ │ internships        │  │
    │ │                    │  │
    │ │ Student │Company│  │  │
    │ │ ─────────────────│  │  │
    │ │ Ali     │OCP    │  │  │
    │ │ Ahmed   │BMCE   │  │  │
    │ │ Fatima  │OCP    │  │  │
    │ │                    │  │
    │ └────────────────────┘  │
    │ ┌────────────────────┐  │
    │ │ Search Box         │  │
    │ │ Filter by Status   │  │
    │ │ View Statistics    │  │
    │ │ Charts/Graphs      │  │
    │ └────────────────────┘  │
    └─────────────────────────┘
```

---

## **2. DATABASE LAYER ARCHITECTURE**

```
APPLICATION LAYER
    │
    ├─ Controllers send Java objects
    │
    ▼
┌──────────────────────────────────────┐
│      HIBERNATE (ORM FRAMEWORK)       │
│                                      │
│  ┌────────────────────────────────┐ │
│  │  Takes Java Object             │ │
│  │  Stagiaire s = new Stagiaire() │ │
│  └─────────────┬──────────────────┘ │
│                │                     │
│  ┌─────────────▼──────────────────┐ │
│  │  Reads Annotations             │ │
│  │  @Entity, @Table, @Column      │ │
│  └─────────────┬──────────────────┘ │
│                │                     │
│  ┌─────────────▼──────────────────┐ │
│  │  Generates SQL                 │ │
│  │  "INSERT INTO stagiaire..."    │ │
│  └─────────────┬──────────────────┘ │
│                │                     │
│  ┌─────────────▼──────────────────┐ │
│  │  Maps Java Types to SQL        │ │
│  │  String → VARCHAR              │ │
│  │  Long → BIGINT                 │ │
│  │  LocalDate → DATE              │ │
│  └────────────────────────────────┘ │
└──────────────┬───────────────────────┘
               │
               ▼
        ┌──────────────┐
        │   JDBC       │
        │ (Connection  │
        │  Manager)    │
        └──────┬───────┘
               │
    ┌──────────┼──────────┐
    │          │          │
    ▼          ▼          ▼
┌────────┐┌────────┐┌────────┐
│Connect ││Execute ││Return  │
│to DB   ││SQL     ││Result  │
└────────┘└────────┘└────────┘
    │          │          │
    └──────────┼──────────┘
               │
               ▼
        ┌─────────────┐
        │    MySQL    │
        │  DATABASE   │
        │             │
        │ ┌─────────┐ │
        │ │ Disk    │ │
        │ │ Storage │ │
        │ └─────────┘ │
        └─────────────┘
```

---

## **3. MVC PATTERN (MODEL-VIEW-CONTROLLER)**

```
┌──────────────────────────────────────────────────────────────────┐
│                           MVC ARCHITECTURE                        │
└──────────────────────────────────────────────────────────────────┘

┌──────────────────────────────┐
│    VIEW (Presentation)       │
│  ┌──────────────────────┐   │
│  │ MainView.fxml        │   │  ◄─ What users see
│  │ StagiaireForm.fxml   │   │     (Windows, Forms,
│  │ StageForm.fxml       │   │      Buttons, Tables)
│  │ style.css            │   │
│  └──────────────────────┘   │
└────────────────┬─────────────┘
                 │
        User clicks button
                 │
                 ▼
┌──────────────────────────────────────────┐
│   CONTROLLER (Logic)                     │
│  ┌────────────────────────────────────┐ │
│  │ MainController                     │ │  ◄─ How it works
│  │ ├─ showHome()                      │ │     (Receives input,
│  │ ├─ openStagiaires()                │ │      validates,
│  │ └─ openEntreprises()               │ │      calls services)
│  │                                    │ │
│  │ StagiaireController                │ │
│  │ └─ handleSave()                    │ │
│  │    ├─ Validate input               │ │
│  │    ├─ Create object                │ │
│  │    └─ Call model to save           │ │
│  └────────────────────────────────────┘ │
└────────────┬──────────────────────────────┘
             │
          Creates/Updates
             │
             ▼
┌──────────────────────────────────────────┐
│   MODEL (Data)                           │
│  ┌────────────────────────────────────┐ │
│  │ Stagiaire                          │ │  ◄─ What is stored
│  │ ├─ id                              │ │     (Entities that
│  │ ├─ nom                             │ │      map to database
│  │ └─ email                           │ │      tables)
│  │                                    │ │
│  │ Entreprise                         │ │
│  │ Stage                              │ │
│  │ Tuteur                             │ │
│  │ Jalon, Evaluation, Rapport         │ │
│  └────────────────────────────────────┘ │
└────────────┬──────────────────────────────┘
             │
         Persisted by
          Hibernate
             │
             ▼
        ┌─────────────┐
        │    MySQL    │
        │  DATABASE   │
        └─────────────┘
```

---

## **4. DATA VALIDATION FLOW**

```
USER ENTERS DATA IN FORM
    │
    ├─ Name: ""
    ├─ Email: ""
    └─ Clicks Save
         │
         ▼
CONTROLLER LAYER
    │
    ├─ READ INPUT ─────────────┐
    │                           │
    ├─ VALIDATE #1: Not Empty  │
    │                           │  Validation Checks:
    │   nom.isEmpty()? NO ✓     │  1. Not null/empty
    │   email.isEmpty()? NO ✓   │  2. Correct format
    │                           │  3. Unique values
    │   PASS ────────────────┐  │  4. Range checks
    │                        │  │
    │   FAIL ────────────────┼──┼─ Display error message
    │                        │  │  Highlight field
    │                        │  │  Do NOT proceed
    │                        │  │
    │                        │  │
    ├─ VALIDATE #2: Email Format
    │                        │
    │   email.contains("@")? │
    │   email.length > 5?    │
    │                        │
    │   PASS ────────────────┤
    │   FAIL ────────────────┼─ Error: "Invalid email"
    │                        │
    │                        │
    ├─ VALIDATE #3: Unique Email
    │                        │
    │   Query: SELECT * FROM │
    │   stagiaire WHERE      │
    │   email = ?            │
    │                        │
    │   Returns EMPTY? ✓ ────┤ (No duplicate)
    │   Returns DATA? ✗ ─────┼─ Error: "Email exists"
    │                        │
    └────────────────────────┘
                │
       ALL VALIDATIONS PASS
                │
                ▼
         CREATE OBJECT
                │
                ▼
         SAVE TO DATABASE
                │
                ▼
    SUCCESS MESSAGE
        │
        ├─ Green color ✅
        ├─ Text: "Succès!"
        └─ Clear form


VALIDATION FAILURE:
────────────────────
User sees:
┌──────────────────────┐
│ ❌ Erreur             │ ◄─ Red text
│ Email déjà utilisé!  │    Error message
└──────────────────────┘

Form is NOT submitted
Data is NOT saved
User can correct and retry
```

---

## **5. RELATIONSHIP VISUALIZATION**

```
SCENARIO: Creating an internship for student "Ali"

STEP 1: Load Dropdown Data
────────────────────────────
StageController.initialize()
    ▼
Query 1: SELECT * FROM stagiaire
    ▼
┌────────────────────────────┐
│ Students Dropdown:         │
│ ☐ Ali                      │
│ ☐ Ahmed                    │
│ ☐ Fatima                   │
└────────────────────────────┘

Query 2: SELECT * FROM tuteur
    ▼
┌────────────────────────────┐
│ Tutors Dropdown:           │
│ ☐ Mohammad (OCP)           │
│ ☐ Ahmed (BMCE)             │
│ ☐ Fatima (Orange)          │
└────────────────────────────┘


STEP 2: User Selects Values
──────────────────────────────
Student: Ali (Stagiaire object with id=1)
Tutor: Mohammad (Tuteur object with id=1)
Start Date: 2024-01-15
End Date: 2024-06-15


STEP 3: Controller Handles Save
─────────────────────────────────
StagiaireController.handleSave()
    ▼
Create Stage object:
    stage = new Stage()
    stage.setStagiaire(ali) ◄─ Stagiaire object
    stage.setTuteur(mohammad) ◄─ Tuteur object
    stage.setDateDebut(2024-01-15)
    stage.setDateFin(2024-06-15)
    stage.setStatut("En cours")


STEP 4: Hibernate Processes
──────────────────────────────
Reads Stage entity:
    @ManyToOne
    @JoinColumn(name = "stagiaire_id")
    private Stagiaire stagiaire;
        ▼
Extracts ID from stagiaire object: 1


Reads Tuteur entity:
    @ManyToOne
    @JoinColumn(name = "tuteur_id")
    private Tuteur tuteur;
        ▼
Extracts ID from tuteur object: 1


STEP 5: SQL Generation
───────────────────────
INSERT INTO stage
(stagiaire_id, tuteur_id, dateDebut, dateFin, statut)
VALUES (1, 1, '2024-01-15', '2024-06-15', 'En cours')


STEP 6: Database State
───────────────────────
STAGIAIRE Table:
id | nom | email
1  | Ali | ali@...

TUTEUR Table:
id | nom | entreprise_id
1  | Mohammad | 1

STAGE Table (NEW ROW):
id | stagiaire_id | tuteur_id | dateDebut | dateFin | statut
1  | 1            | 1         | 2024-01-15| 2024-06-15| En cours

RELATIONSHIPS CREATED:
Ali ──(has internship)──► Stage ◄──(assigned to)── Mohammad
```

---

## **6. QUERY EXECUTION FLOW**

```
┌────────────────────────────────────────────────────────────────┐
│         QUERY EXECUTION: Loading all students                  │
└────────────────────────────────────────────────────────────────┘

JAVA CODE:
──────────
List<Stagiaire> students = session
    .createQuery("from Stagiaire", Stagiaire.class)
    .list();
         │
         ▼
HIBERNATE PROCESSING:
─────────────────────
HQL: "from Stagiaire"
     │
     ├─ Identifies entity: Stagiaire
     │
     ├─ Checks annotations:
     │  @Entity
     │  @Table(name = "stagiaire")
     │
     └─ Converts to SQL:
        SELECT * FROM stagiaire
         │
         ▼
JDBC/MySQL EXECUTION:
─────────────────────
JDBC driver sends SQL to MySQL
MySQL parses the query
MySQL executes: FULL TABLE SCAN
MySQL returns all rows
         │
         ▼
RESULT SET:
───────────
Row 1: id=1, nom="Ali", email="ali@student.ma"
Row 2: id=2, nom="Ahmed", email="ahmed@student.ma"
Row 3: id=3, nom="Fatima", email="fatima@student.ma"
         │
         ▼
HIBERNATE MAPPING:
──────────────────
Converts each row to Java object:

Row 1 → new Stagiaire()
        .setId(1)
        .setNom("Ali")
        .setEmail("ali@student.ma")

Row 2 → new Stagiaire()
        .setId(2)
        .setNom("Ahmed")
        .setEmail("ahmed@student.ma")

Row 3 → new Stagiaire()
        .setId(3)
        .setNom("Fatima")
        .setEmail("fatima@student.ma")
         │
         ▼
COLLECTION RETURNED:
───────────────────
List<Stagiaire> = [
    Stagiaire(1, "Ali", "ali@..."),
    Stagiaire(2, "Ahmed", "ahmed@..."),
    Stagiaire(3, "Fatima", "fatima@...")
]
         │
         ▼
DISPLAY IN UI:
──────────────
ComboBox populated with values:
┌──────────────────────────┐
│ ☐ Ali                    │ ◄─ Display: toString()
│ ☐ Ahmed                  │    Which returns the nom field
│ ☐ Fatima                 │
└──────────────────────────┘

When selected:
selectedStudent = students.get(0) // Stagiaire object
selectedStudent.getNom()  // Returns "Ali"
selectedStudent.getId()   // Returns 1
```

---

## **7. ERROR HANDLING FLOW**

```
OPERATION: Save new student

SCENARIO: Email already exists

TRY BLOCK:
──────────
transaction = session.beginTransaction()
    ▼
Create object: new Stagiaire("Ahmed", "ali@student.ma")
    ▼
session.persist(stagiaire)
    ▼
Hibernate generates SQL INSERT
    ▼
Send to MySQL
    ▼
MySQL executes...
    ▼
❌ ERROR: Duplicate email!
    ▼
    EXCEPTION THROWN
    │
    └─ org.hibernate.exception.ConstraintViolationException
       (from @Column(unique = true, nullable = false))


CATCH BLOCK:
────────────
catch (Exception e) {
    ✓ Transaction still open
    │
    ├─ if (transaction != null)
    │      transaction.rollback()
    │      │
    │      └─ UNDO changes
    │         Cancel INSERT
    │         Restore to previous state
    │
    ├─ lblStatus.setText("Erreur: Email already exists")
    │  │
    │  └─ Display error message to user
    │
    └─ e.printStackTrace()
       Log error for debugging


FINALLY BLOCK:
──────────────
Always executes:
    │
    ├─ session.close()
    │  Closes database connection
    │  Releases resources
    │
    └─ factory.close()
       Closes SessionFactory
       Cleanup complete


RESULT:
───────
UI shows:
┌─────────────────────────────┐
│ ❌ Erreur                   │
│ Email: ali@student.ma       │
│ already exists              │
└─────────────────────────────┘

Database state: UNCHANGED
    (Email not inserted)
    (No partial/corrupt data)

User can try again with different email
```

---

## **8. TRANSACTION LIFECYCLE**

```
TRANSACTION STATE DIAGRAM:

                    ┌──────────────────┐
                    │    IDLE STATE    │
                    │ (Not in Txn)     │
                    └────────┬─────────┘
                             │
              User saves data
                             │
                             ▼
                    ┌──────────────────┐
                    │ BEGIN TRANSACTION │
                    │ transaction =     │
                    │ session.begin...()│
                    └────────┬─────────┘
                             │
         ┌─────────────┬─────────────────┬─────────────┐
         │             │                 │             │
         ▼             ▼                 ▼             ▼
    ┌────────┐ ┌──────────┐ ┌──────────┐ ┌──────────┐
    │CREATE  │ │READ      │ │UPDATE    │ │DELETE    │
    │INSERT  │ │SELECT    │ │MODIFY    │ │REMOVE    │
    └────┬───┘ └──────────┘ └──────────┘ └──────────┘
         │
         │
    ┌────▼────────────────────────────────────────────────┐
    │   MONITORING STATE:                                 │
    │   ┌─────────────────────────────────────────────┐   │
    │   │ Changes tracked:                            │   │
    │   │ ✓ New objects created                       │   │
    │   │ ✓ Existing objects modified                 │   │
    │   │ ✓ Objects to be deleted marked             │   │
    │   │ ✓ All in transaction context               │   │
    │   └─────────────────────────────────────────────┘   │
    └────┬────────────────────────────────────────────────┘
         │
         ▼
    ┌──────────────────────────────────────────┐
    │ DECISION POINT:                          │
    │                                          │
    │ Everything OK? All operations valid?     │
    └──┬───────────────────────────────────┬───┘
       │                                   │
       │ YES                               │ NO (ERROR)
       │                                   │
       ▼                                   ▼
    ┌────────────────────┐    ┌────────────────────┐
    │ COMMIT             │    │ ROLLBACK           │
    │ transaction.commit()    │ transaction.rollback()
    └────────┬───────────┘    └────────┬───────────┘
             │                         │
    ┌────────▼────────────┐   ┌────────▼───────────┐
    │ PERSIST CHANGES:    │   │ DISCARD CHANGES:   │
    │ • Send SQL to MySQL │   │ • Undo all changes │
    │ • Write to disk     │   │ • Reset to before  │
    │ • Changes permanent │   │ • No data modified │
    └────────┬───────────┘    └────────┬───────────┘
             │                         │
             └─────────────┬───────────┘
                           │
                           ▼
                    ┌──────────────────┐
                    │   CLOSED STATE   │
                    │ (Txn Complete)   │
                    │ session.close()  │
                    └──────────────────┘


ATOMICITY GUARANTEE:
────────────────────
Either ALL changes are saved, or NONE are saved.
No partial/corrupt states possible!

Example with 2 INSERTs:
┌──────────────────────────┐
│ BEGIN TRANSACTION        │
│                          │
│ INSERT Stagiaire #1 ✓    │
│ INSERT Stagiaire #2 ✗    │ (Error: Duplicate email)
│                          │
│ ROLLBACK (ERROR)         │
│                          │
│ Result:                  │
│ NEITHER #1 nor #2 saved  │
│ Database unchanged       │
└──────────────────────────┘
```

---

## **9. SESSION & CONNECTION POOLING**

```
WHAT HAPPENS WHEN YOU SAVE DATA:

┌─────────────────────────────────────────────────────────────┐
│  APPLICATION CODE                                           │
└─────────────────────────────────────────────────────────────┘
    │
    ├─ SessionFactory factory = new Configuration()
    │                          .buildSessionFactory()
    │  ▼
    │  Creates: Factory object (created once, reused many times)
    │
    ├─ Session session = factory.openSession()
    │  ▼
    │  Opens: Connection to MySQL server
    │
    ├─ session.persist(object)
    │  ▼
    │  Queues: Operation (INSERT, UPDATE, DELETE)
    │
    ├─ transaction.commit()
    │  ▼
    │  Executes: All queued operations
    │
    └─ session.close()
       ▼
       Closes: Database connection
       Returns: To connection pool for reuse


BEST PRACTICE:
──────────────
Instead of creating new factory each time:

❌ WRONG (Every time):
   SessionFactory factory = new Configuration().buildSessionFactory()
   Session session = factory.openSession()
   // Use session
   factory.close()

✅ RIGHT (Factory once, sessions many times):
   static SessionFactory factory = 
       new Configuration().buildSessionFactory()
   
   // Use many times:
   for (int i = 0; i < 100; i++) {
       Session session = factory.openSession()
       // Use session
       session.close()
   }
   
   // Cleanup at end:
   factory.close()


WHY?
────
Building SessionFactory is expensive (time/memory)
Sessions are lightweight and reusable
Each request gets its own session from factory
Sessions should be closed promptly
```

---

## **10. ENTITY LIFECYCLE**

```
STAGIAIRE OBJECT LIFECYCLE:

Step 1: TRANSIENT STATE
──────────────────────
Stagiaire s = new Stagiaire("Ahmed", "ahmed@m.ma")
    │
    ▼
┌──────────────────────────┐
│ Object exists in memory  │
│ But NOT in database      │
│ Hibernate doesn't know   │
│ about it yet             │
└──────────────────────────┘


Step 2: PERSISTENT STATE
────────────────────────
Session session = factory.openSession()
session.persist(s)  // Register with Hibernate
    │
    ▼
┌──────────────────────────┐
│ Object is registered     │
│ with Hibernate session   │
│ Changes are tracked      │
│ When transaction commits,│
│ INSERT is executed       │
└──────────────────────────┘


Step 3: MANAGED STATE
─────────────────────
transaction.commit()
    │
    ▼
MySQL executes INSERT
    │
    ▼
┌──────────────────────────┐
│ Object is in database    │
│ With ID assigned         │
│ Still attached to        │
│ session                  │
│ Can modify and update    │
└──────────────────────────┘


Step 4: DETACHED STATE
──────────────────────
session.close()
    │
    ▼
┌──────────────────────────┐
│ Object disconnected from │
│ session/database         │
│ Still in memory          │
│ Changes NOT tracked      │
│ Can still use the object │
│ but modifications won't  │
│ be saved automatically   │
└──────────────────────────┘


Step 5: REMOVED STATE (Optional)
────────────────────────────────
session.remove(s)
transaction.commit()
    │
    ▼
DELETE executed in database
    │
    ▼
┌──────────────────────────┐
│ Object deleted from      │
│ database                 │
│ Still exists in memory   │
│ Can be used in Java      │
│ but won't reflect DB     │
└──────────────────────────┘


STATE TRANSITIONS:

NEW → TRANSIENT
     ↓
PERSIST() → PERSISTENT
     ↓
COMMIT() → MANAGED
     ↓
CLOSE() → DETACHED
     ↓
REATTACH() → PERSISTENT (again)
     ↓
REMOVE() → REMOVED
     ↓
COMMIT() → DELETED (from DB)
```

---

## **11. KEY ARCHITECTURAL PRINCIPLES**

```
┌──────────────────────────────────────────────────────────────────┐
│                SOLID PRINCIPLES IN THIS PROJECT                 │
└──────────────────────────────────────────────────────────────────┘

1. SINGLE RESPONSIBILITY PRINCIPLE
   ─────────────────────────────────
   
   StagiaireController
   └─ Only handles UI events for student form
      ✓ Get input
      ✓ Validate
      ✓ Call persistence layer
   
   Stagiaire (Model)
   └─ Only represents student data
      ✓ Store properties
      ✓ Getters/setters
      ✗ No database logic (Hibernate handles it)
      ✗ No validation logic (Controller handles it)
   
   Hibernate
   └─ Only handles database operations
      ✓ Object ↔ SQL conversion
      ✓ Query execution
      ✗ No business logic
      ✗ No UI logic


2. OPEN/CLOSED PRINCIPLE
   ──────────────────────
   
   ✓ Open for extension:
     Can add new entity classes (e.g., Certificat.java)
     Can add new controllers (e.g., CertificatController.java)
     Database automatically adapts
   
   ✓ Closed for modification:
     Don't need to change existing code
     New features don't require rewrites


3. DEPENDENCY INVERSION
   ────────────────────
   
   Controller depends on Model, not other way around
   
   ❌ BAD:
   Controller → Stagiaire → Database
               (Stagiaire imports Controller)
   
   ✓ GOOD:
   Controller imports Stagiaire
   Stagiaire ← Controller → Database
   (Clear dependency direction)


4. INTERFACE SEGREGATION
   ─────────────────────
   
   Controllers only depend on needed Hibernat methods:
   • session.persist()
   • session.createQuery()
   • Not the entire 50-method Session interface
   
   (Only use what you need)


5. LISKOV SUBSTITUTION
   ───────────────────
   
   All Entities follow same pattern:
   • @Entity annotation
   • @Id @GeneratedValue
   • Getters/setters
   
   Can be used interchangeably in generic code:
   public void save(Object entity) {
       session.persist(entity)
   }
```

---

This completes the comprehensive project documentation!

---
