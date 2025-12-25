# 📚 Gestion et Suivi des Stages - Project Analysis

## **Overview**
This is a **desktop application** that helps manage and track internship programs. It allows administrators to register students, companies, tutors, and create internship records with evaluations, milestones, and reports.

---

## **🛠️ Technologies Used**

### **Programming Language**
- **Java 21** - Modern Java with latest features

### **User Interface Framework**
- **JavaFX 21.0.1** - Desktop UI library
  - Used for creating windows, buttons, forms, tables, and charts
  - FXML (XML-based markup) for UI layout

### **Database & ORM**
- **Hibernate 6.4.0** - Object-Relational Mapping framework
  - Converts Java objects to database tables automatically
  - Handles database queries and relationships
- **MySQL 8.2.0** - Relational database
  - Stores all data (students, companies, stages, etc.)

### **PDF Generation**
- **iText 5.5.13** - PDF creation library
  - Generates internship convention documents automatically

### **Build Tool**
- **Maven 3** - Project dependency management and building
  - Manages all libraries and compiles code

### **Utilities**
- **Lombok 1.18.30** - Code generation library
  - Automatically creates getters/setters (@Getter, @Setter)
  - Reduces boilerplate code

---

## **📁 Project Structure**

```
GestionSuiviStages/
├── pom.xml                          # Dependencies configuration
├── src/
│   ├── main/
│   │   ├── java/org/example/
│   │   │   ├── Launcher.java        # Entry point for the application
│   │   │   ├── Main.java            # JavaFX application starter
│   │   │   ├── controller/          # GUI logic & event handlers
│   │   │   ├── model/               # Database entity classes
│   │   │   ├── dao/                 # Data Access Objects (empty - using Hibernate)
│   │   │   └── service/             # Business logic (PDFService)
│   │   └── resources/
│   │       ├── hibernate.cfg.xml    # Database connection settings
│   │       ├── css/style.css        # Visual styling
│   │       └── view/                # FXML UI layout files
│   └── test/java/                   # Unit tests (if any)
└── target/                          # Compiled code (generated)
```

---

## **📊 File Descriptions**

### **Core Application Files**

| File | Purpose |
|------|---------|
| `Launcher.java` | Entry point - starts the application |
| `Main.java` | Loads MainView.fxml and displays the main window (JavaFX Application) |

### **Controller Classes (User Interface Logic)**

| File | Purpose |
|------|---------|
| `MainController.java` | Dashboard - shows statistics, search, filter, and stage table |
| `StagiaireController.java` | Form to add new students (name, email) |
| `StageController.java` | Form to create new internships (assign student, tutor, dates) |
| `EntrepriseController.java` | Form to add new companies (name, city) |
| `TuteurController.java` | Form to add new tutors (name, email, company) |
| `StageDetailController.java` | Details view for a specific internship |
| `StagiaireListController.java` | Display list of all students |

### **Model Classes (Database Tables)**

| File | Database Table | Purpose |
|------|---|---------|
| `Stagiaire.java` | `stagiaire` | Student entity (id, name, email) |
| `Entreprise.java` | `entreprise` | Company entity (id, name, city) |
| `Tuteur.java` | `tuteur` | Tutor/Supervisor entity (id, name, email, company) |
| `Stage.java` | `stage` | Internship entity (id, student, tutor, dates, status) |
| `Evaluation.java` | `evaluation` | Internship grades (id, criteria, grade 0-20, weight) |
| `Jalon.java` | `jalon` | Internship milestones (id, title, date) |
| `Rapport.java` | `rapport` | Internship reports (id, file path, submission date) |

### **Service Classes (Business Logic)**

| File | Purpose |
|------|---------|
| `PDFService.java` | Generates internship convention documents in PDF format |

### **Configuration Files**

| File | Purpose |
|------|---------|
| `hibernate.cfg.xml` | Database connection details & entity mappings |
| `pom.xml` | Maven dependencies (libraries used) |
| `style.css` | Styling for JavaFX UI (colors, fonts, sizes) |

### **View Files (FXML - UI Layouts)**

| File | Purpose |
|------|---------|
| `MainView.fxml` | Main window with sidebar navigation |
| `StagiaireForm.fxml` | Form for adding students |
| `StagiaireList.fxml` | List view for all students |
| `EntrepriseForm.fxml` | Form for adding companies |
| `TuteurForm.fxml` | Form for adding tutors |
| `StageForm.fxml` | Form for creating internships |
| `StageDetail.fxml` | Detailed view of an internship |

---

## **🗄️ Database Structure**

### **Entity-Relationship Diagram (Simplified)**

```
┌─────────────────────┐
│    STAGIAIRE        │
│ (Student)           │
├─────────────────────┤
│ id (PK)             │
│ nom                 │
│ email (unique)      │
└─────────────────────┘
         │
         │ N..1
         │
    ┌────┴─────────────────┬──────────────┐
    │                      │              │
    │                  Has          Has   │
    │                      │              │
    │                      ▼              ▼
    │              ┌─────────────┐  ┌─────────────────┐
    │              │  STAGE      │  │   TUTEUR        │
    │              │ (Internship)│  │   (Supervisor)  │
    │              ├─────────────┤  ├─────────────────┤
    │              │ id (PK)     │  │ id (PK)         │
    │              │ stagiaire_id│◄─┤ nom             │
    │              │ tuteur_id   │  │ email           │
    │              │ dateDebut   │  │ entreprise_id   │
    │              │ dateFin     │  └─────────────────┘
    │              │ statut      │          ▲
    │              └─────────────┘          │
    │                      │                │
    │      ┌───────────────┼────────┐       │
    │      │               │        │       │
    │      ▼               ▼        ▼       │
    │  ┌────────────┐ ┌────────┐ ┌──────┐  │
    │  │ EVALUATION │ │ JALON  │ │RAPPORT   │
    │  ├────────────┤ ├────────┤ ├──────┤  │
    │  │ id (PK)    │ │ id (PK)│ │ id   │  │
    │  │ stage_id(FK)│ │stage_id│ │stage │  │
    │  │ critere    │ │ titre  │ │ url  │  │
    │  │ note (0-20)│ │ date   │ │ date │  │
    │  │ poids      │ └────────┘ └──────┘  │
    │  └────────────┘                       │
    │                                       │
    │      ┌──────────────────────────────┘
    │      │
    │      ▼
    │  ┌──────────────┐
    │  │  ENTREPRISE  │
    │  │  (Company)   │
    │  ├──────────────┤
    │  │ id (PK)      │
    │  │ nom          │
    │  │ ville        │
    │  └──────────────┘
    │
    └─────────────────────────────────────────►
```

### **Table Descriptions**

#### **1. STAGIAIRE (Student)**
```sql
CREATE TABLE stagiaire (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  nom VARCHAR(255) NOT NULL,
  email VARCHAR(255) NOT NULL UNIQUE
);
```
**Purpose:** Store information about students doing internships.

---

#### **2. ENTREPRISE (Company)**
```sql
CREATE TABLE entreprise (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  nom VARCHAR(255) NOT NULL,
  ville VARCHAR(255)
);
```
**Purpose:** Store companies where internships take place.

---

#### **3. TUTEUR (Tutor/Supervisor)**
```sql
CREATE TABLE tuteur (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  nom VARCHAR(255) NOT NULL,
  email VARCHAR(255),
  entreprise_id BIGINT NOT NULL,
  FOREIGN KEY (entreprise_id) REFERENCES entreprise(id)
);
```
**Purpose:** Store supervisors working at companies. Each tutor belongs to ONE company, but a company can have MULTIPLE tutors.

---

#### **4. STAGE (Internship)**
```sql
CREATE TABLE stage (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  stagiaire_id BIGINT NOT NULL,
  tuteur_id BIGINT NOT NULL,
  dateDebut DATE,
  dateFin DATE,
  statut VARCHAR(50), -- "En cours", "Terminé", "Annulé"
  FOREIGN KEY (stagiaire_id) REFERENCES stagiaire(id),
  FOREIGN KEY (tuteur_id) REFERENCES tuteur(id)
);
```
**Purpose:** Store internship records linking students to tutors with dates.

---

#### **5. JALON (Milestone)**
```sql
CREATE TABLE jalon (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  titre VARCHAR(255),
  date DATE,
  stage_id BIGINT NOT NULL,
  FOREIGN KEY (stage_id) REFERENCES stage(id)
);
```
**Purpose:** Track important dates/milestones during an internship (e.g., "Mid-term review", "Final presentation").

---

#### **6. EVALUATION (Assessment)**
```sql
CREATE TABLE evaluation (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  critere VARCHAR(255), -- Assessment criteria (e.g., "Technical Skills", "Communication")
  note DOUBLE, -- Score from 0 to 20
  poids INT, -- Weight/importance (e.g., 2 for important, 1 for less important)
  stage_id BIGINT NOT NULL,
  FOREIGN KEY (stage_id) REFERENCES stage(id)
);
```
**Purpose:** Store internship evaluations with weighted grades. Multiple evaluations per internship.
**Example:** 
- Criteria: "Technical Skills", Grade: 18, Weight: 2
- Criteria: "Teamwork", Grade: 16, Weight: 1
- Average = (18×2 + 16×1) / (2+1) = 17.33

---

#### **7. RAPPORT (Report)**
```sql
CREATE TABLE rapport (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  url VARCHAR(255), -- File path/URL
  dateDepot DATE, -- Submission date
  stage_id BIGINT NOT NULL,
  FOREIGN KEY (stage_id) REFERENCES stage(id)
);
```
**Purpose:** Store internship reports (documents, files) submitted by students.

---

## **🔄 Data Flow & Relationships**

### **Creating an Internship (Workflow)**

```
1. Create Company → ENTREPRISE
   (Name: "OCP", City: "Casablanca")
   
2. Create Tutor → TUTEUR
   (Name: "Ahmed", Email: "ahmed@ocp.ma", Company: OCP)
   
3. Create Student → STAGIAIRE
   (Name: "Ali", Email: "ali@student.ma")
   
4. Create Internship → STAGE
   (Student: Ali, Tutor: Ahmed, Start: 2024-01-15, End: 2024-06-15)
   
5. Add Milestones → JALON
   (Internship: Ali@OCP, Milestone: "Kick-off meeting", Date: 2024-01-20)
   
6. Add Evaluations → EVALUATION
   (Internship: Ali@OCP, Criteria: "Communication", Grade: 18, Weight: 2)
   
7. Submit Report → RAPPORT
   (Internship: Ali@OCP, File: "report.pdf", Date: 2024-06-15)
```

---

## **🎯 Key Features**

### **1. Internship Management**
- ✅ Create and register students
- ✅ Register companies and supervisors
- ✅ Create internship records
- ✅ Assign students to supervisors and companies

### **2. Tracking**
- ✅ Track milestones (important dates during internship)
- ✅ Record evaluations with weighted grades
- ✅ Manage reports/documents

### **3. Dashboard**
- ✅ View all internships in a table
- ✅ Search by student name, company, or status
- ✅ Filter by internship status ("En cours", "Terminé", "Annulé")
- ✅ View statistics (count of active/completed internships)
- ✅ Display charts/graphs

### **4. PDF Generation**
- ✅ Generate "Convention de Stage" (Internship Convention) documents
- ✅ Include student, company, and tutor information
- ✅ Include internship dates and status

---

## **💻 How the Application Works**

### **Step 1: Launch**
- User runs `Launcher.java` → calls `Main.java`
- JavaFX loads `MainView.fxml` (the main window with sidebar)

### **Step 2: Navigate**
- Sidebar has buttons: "Accueil" (Home), "Stagiaires" (Students), "Entreprises" (Companies), etc.
- Each button calls a method in `MainController` that shows different content

### **Step 3: Data Entry**
- User clicks "🎓 Stagiaires" → Opens `StagiaireForm.fxml`
- Controller: `StagiaireController` handles form submission
- Data gets saved to MySQL database via Hibernate

### **Step 4: View Data**
- Click "🏠 Accueil" → Dashboard shows:
  - Table with all internships
  - Search box to filter
  - Statistics cards
  - Charts

### **Step 5: Generate PDF**
- Click a button to generate internship convention
- `PDFService` creates PDF with all internship details

---

## **🔐 Database Connection**

The application connects to MySQL automatically:

```xml
<!-- hibernate.cfg.xml -->
<property name="connection.url">jdbc:mysql://localhost:3306/gestion_stages</property>
<property name="connection.username">root</property>
<property name="connection.password"></property>
```

- **Database Name:** `gestion_stages`
- **Server:** localhost (same computer)
- **Port:** 3306 (MySQL default)
- **Auto-Creation:** Tables are created automatically if they don't exist

---

## **📝 Summary for Teacher Explanation**

**"This is a desktop application for managing internship programs."**

**The Three Layers:**

1. **Presentation Layer (UI)** 
   - JavaFX creates windows and forms
   - FXML defines the layout (like HTML)
   - CSS styles the appearance

2. **Business Logic Layer (Controllers)**
   - Java controllers handle user actions
   - Validate input data
   - Call database operations

3. **Data Layer (Database)**
   - MySQL stores all information
   - Hibernate automatically converts Java objects to database tables
   - No SQL queries needed (Hibernate writes them automatically)

**Technologies Summary:**
- **Java 21** - Programming language
- **JavaFX** - Desktop UI framework
- **Hibernate** - Database ORM
- **MySQL** - Database
- **Maven** - Build tool

**What it Does:**
- ✅ Register students, companies, supervisors
- ✅ Create internship records with dates
- ✅ Track progress with milestones
- ✅ Record evaluations and grades
- ✅ Generate PDF documents
- ✅ Search and filter internships
- ✅ Display statistics and charts

---
