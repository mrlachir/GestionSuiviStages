# 📂 Each File - Content & Key Functions

## **1. STAGIAIRE.java** (Model - Student)

**What it stores:**
- `id` - Student unique ID
- `nom` - Student name
- `email` - Student email (unique)

**Key Functions:**
```java
getters/setters:
├─ getId()
├─ getNom() / setNom()
└─ getEmail() / setEmail()

constructors:
├─ Stagiaire()              // Empty
└─ Stagiaire(nom, email)    // With data

toString()
└─ Returns: student name (for dropdowns)
```

**Rules:**
- Email must be UNIQUE
- Name & Email cannot be NULL
- Auto-incremented ID

---

## **2. ENTREPRISE.java** (Model - Company)

**What it stores:**
- `id` - Company unique ID
- `nom` - Company name
- `ville` - City location

**Key Functions:**
```java
getters/setters:
├─ getId()
├─ getNom() / setNom()
├─ getVille() / setVille()
└─ getTuteurs()     // List of supervisors

constructors:
├─ Entreprise()
└─ Entreprise(nom, ville)

toString()
└─ Returns: company name
```

**Rules:**
- Name cannot be NULL
- Can have MANY tutors (1-to-N relationship)

---

## **3. TUTEUR.java** (Model - Supervisor)

**What it stores:**
- `id` - Supervisor unique ID
- `nom` - Supervisor name
- `email` - Supervisor email
- `entreprise` - Reference to company (Foreign Key)

**Key Functions:**
```java
getters/setters:
├─ getId()
├─ getNom() / setNom()
├─ getEmail() / setEmail()
└─ getEntreprise() / setEntreprise()

constructors:
├─ Tuteur()
└─ Tuteur(nom, email, entreprise)

toString()
└─ Returns: "Name (Company)"
```

**Rules:**
- Name cannot be NULL
- Must belong to ONE company (Foreign Key)
- Many tutors can be at one company

---

## **4. STAGE.java** (Model - Internship)

**What it stores:**
- `id` - Internship unique ID
- `dateDebut` - Start date
- `dateFin` - End date
- `statut` - Status ("En cours", "Terminé", "Annulé")
- `stagiaire` - Reference to student
- `tuteur` - Reference to supervisor
- `jalons` - List of milestones
- `evaluations` - List of evaluations
- `rapports` - List of reports

**Key Functions:**
```java
getters/setters:
├─ getId()
├─ getDateDebut() / setDateDebut()
├─ getDateFin() / setDateFin()
├─ getStatut() / setStatut()
├─ getStagiaire() / setStagiaire()
├─ getTuteur() / setTuteur()
├─ getJalons() / setJalons()
├─ getEvaluations() / setEvaluations()
└─ getRapports() / setRapports()

constructors:
├─ Stage()
└─ Stage(stagiaire, tuteur, dateDebut, dateFin)

CUSTOM FUNCTIONS:
└─ calculateAverageGrade()
   ├─ Calculates weighted average
   ├─ (grade × weight) / total weight
   └─ Returns: double (0.0 to 20.0)
```

**Rules:**
- Links student to supervisor
- Default status: "En cours"
- Can have multiple milestones, evaluations, reports

---

## **5. JALON.java** (Model - Milestone)

**What it stores:**
- `id` - Milestone unique ID
- `titre` - Title/name
- `date` - Date of milestone
- `stage` - Reference to internship

**Key Functions:**
```java
getters/setters:
├─ getId()
├─ getTitre() / setTitre()
├─ getDate() / setDate()
└─ getStage() / setStage()

constructors:
├─ Jalon()
└─ Jalon(titre, date, stage)
```

**Rules:**
- Belongs to ONE internship
- Examples: "Kick-off meeting", "Final presentation"

---

## **6. EVALUATION.java** (Model - Assessment/Grade)

**What it stores:**
- `id` - Evaluation unique ID
- `critere` - What's being evaluated
- `note` - Grade (0-20)
- `poids` - Weight (importance)
- `stage` - Reference to internship

**Key Functions:**
```java
getters/setters:
├─ getId()
├─ getCritere() / setCritere()
├─ getNote() / setNote()
├─ getPoids() / setPoids()
└─ getStage() / setStage()

constructors:
├─ Evaluation()
└─ Evaluation(critere, note, poids, stage)
```

**Rules:**
- Belongs to ONE internship
- Multiple evaluations per internship
- Used to calculate weighted average

---

## **7. RAPPORT.java** (Model - Report/Document)

**What it stores:**
- `id` - Report unique ID
- `url` - File path or URL
- `dateDepot` - Submission date
- `stage` - Reference to internship

**Key Functions:**
```java
getters/setters:
├─ getId()
├─ getUrl() / setUrl()
├─ getDateDepot() / setDateDepot()
└─ getStage() / setStage()

constructors:
├─ Rapport()
└─ Rapport(url, dateDepot, stage)
```

**Rules:**
- Belongs to ONE internship
- Stores document file paths

---

## **8. MainController.java** (Controller - Dashboard)

**Main Variables:**
```java
@FXML StackPane contentArea
    └─ Where content is displayed

int countPlanifie, countEnCours, countTermine, countAnnule
    └─ Count of internships by status
```

**Key Functions:**
```java
initialize()
└─ Called when app starts → shows home page

showHome()
├─ Display dashboard
├─ Load all internships from database
├─ Create search bar
├─ Create table with results
├─ Show statistics cards
└─ Show charts

loadStagesFromDB()
├─ Query: SELECT * FROM stage
└─ Returns: List of all internships

updateStageStatuses()
└─ Auto-update status based on dates

openStagiaires()
└─ Load StagiaireForm.fxml

openEntreprises()
└─ Load EntrepriseForm.fxml

openTuteurs()
└─ Load TuteurForm.fxml

openStages()
└─ Load StageForm.fxml
```

**Rules:**
- Updates internship status automatically
- Provides search & filter functionality

---

## **9. StagiaireController.java** (Controller - Student Form)

**Main Variables:**
```java
@FXML TextField txtNom
@FXML TextField txtEmail
@FXML Label lblStatus
```

**Key Functions:**
```java
handleSave()
├─ Get values from form
├─ Validate (not empty)
├─ Create Stagiaire object
├─ Connect to database
├─ Begin transaction
├─ Save to database
├─ Commit transaction
├─ Show success/error message
└─ Clear form
```

**Rules:**
- Email must be valid
- Both fields required
- Shows green message on success
- Shows red message on error

---

## **10. EntrepriseController.java** (Controller - Company Form)

**Main Variables:**
```java
@FXML TextField txtNom
@FXML TextField txtVille
@FXML Label lblStatus
```

**Key Functions:**
```java
handleSave()
├─ Get name and city
├─ Validate
├─ Create Entreprise object
├─ Save to database
├─ Show message
└─ Clear form
```

**Rules:**
- Both fields required
- Simple form with 2 fields

---

## **11. TuteurController.java** (Controller - Supervisor Form)

**Main Variables:**
```java
@FXML TextField txtNom
@FXML TextField txtEmail
@FXML ComboBox cmbEntreprise
@FXML Label lblStatus
```

**Key Functions:**
```java
initialize()
└─ Load companies into dropdown

loadEntreprises()
├─ Query: SELECT * FROM entreprise
├─ Populate dropdown
└─ User selects which company

handleSave()
├─ Get name and selected company
├─ Validate
├─ Create Tuteur object
├─ Link to company
├─ Save to database
└─ Show message
```

**Rules:**
- Must select a company
- Name is required
- Creates link between tutor and company

---

## **12. StageController.java** (Controller - Internship Form)

**Main Variables:**
```java
@FXML ComboBox cmbStagiaire
@FXML ComboBox cmbTuteur
@FXML DatePicker dpDebut
@FXML DatePicker dpFin
@FXML Label lblStatus
```

**Key Functions:**
```java
initialize()
└─ Load students and tutors

loadData()
├─ Query: SELECT * FROM stagiaire
├─ Query: SELECT * FROM tuteur
├─ Populate both dropdowns
└─ Ready for user selection

handleSave()
├─ Get selected student
├─ Get selected tutor
├─ Get start and end dates
├─ Validate all required
├─ Create Stage object
├─ Set status to "En cours"
├─ Save to database
└─ Show message
```

**Rules:**
- Student required
- Tutor required
- Start date required
- Links student to supervisor

---

## **13. PDFService.java** (Service - PDF Generation)

**Key Functions:**
```java
generateConvention(Stage stage, String filePath)
├─ Create PDF document
├─ Add title: "CONVENTION DE STAGE"
├─ Add student info
├─ Add company info
├─ Add tutor info
├─ Add internship dates
├─ Add status
├─ Add signature lines
├─ Add footer with date
└─ Save to file

getCell(String text, int alignment)
└─ Helper function to style table cells
```

**Rules:**
- Creates professional PDF
- Includes all internship details
- Has signature lines for employer and student

---

## **Database Related Files**

### **hibernate.cfg.xml** (Configuration)
```
Configures:
├─ Database connection
│  └─ jdbc:mysql://localhost:3306/gestion_stages
├─ Username & password
├─ MySQL dialect
├─ Auto-create tables
└─ All entity mappings
```

### **style.css** (Styling)
```
Styles:
├─ Sidebar appearance
├─ Buttons
├─ Forms
├─ Tables
└─ Colors and fonts
```

### **FXML Files** (7 Layout Files)
```
MainView.fxml
└─ Main window with sidebar

StagiaireForm.fxml
└─ Student form (name, email)

EntrepriseForm.fxml
└─ Company form (name, city)

TuteurForm.fxml
└─ Supervisor form (name, email, company)

StageForm.fxml
└─ Internship form (student, tutor, dates)

StageDetail.fxml
└─ Details view for internship

StagiaireList.fxml
└─ List of all students
```

---

## **Quick Summary Table**

| File | Type | Main Purpose |
|------|------|-------------|
| Stagiaire.java | Model | Store student data |
| Entreprise.java | Model | Store company data |
| Tuteur.java | Model | Store supervisor data |
| Stage.java | Model | Store internship & calculate grades |
| Jalon.java | Model | Store milestones |
| Evaluation.java | Model | Store grades/assessments |
| Rapport.java | Model | Store reports/documents |
| MainController.java | Controller | Dashboard & navigation |
| StagiaireController.java | Controller | Add students |
| EntrepriseController.java | Controller | Add companies |
| TuteurController.java | Controller | Add supervisors |
| StageController.java | Controller | Create internships |
| PDFService.java | Service | Generate PDF documents |

---

## **Database Operations**

### **CREATE (Insert)**
- StagiaireController → session.persist(stagiaire)
- EntrepriseController → session.persist(entreprise)
- TuteurController → session.persist(tuteur)
- StageController → session.persist(stage)

### **READ (Query)**
- MainController → session.createQuery("from Stage").list()
- StageController → session.createQuery("from Stagiaire").list()
- TuteurController → session.createQuery("from Entreprise").list()

### **UPDATE**
- Modify object properties
- Commit transaction
- Hibernate saves changes

### **DELETE**
- session.remove(object)
- Commit transaction

---

**That's it! Each file has a specific job. Models store data, Controllers handle user input, Services handle special tasks like PDF generation.** 🎯

