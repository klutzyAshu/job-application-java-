# 💼 getHired — Job Portal

> **"Because sending your résumé to 47 companies and getting 0 replies wasn't enough pain."** 😭💻

**getHired** is a desktop-based Job Portal application developed using **Java Swing** and **MySQL/MariaDB**.

The application allows employees to search and apply for jobs while employers can create job listings and manage applications.

---

## ✨ Features

### 👨‍💻 Employee

* 🔐 Employee Login
* 📝 Employee Registration
* 🔎 Search available jobs
* 📋 Browse all available jobs
* 👀 View complete job details
* 📩 Apply for jobs
* 📜 View application history
* 🌙 Dark / ☀️ Light theme
* 🎨 Modern rounded Swing interface

### 🏢 Employer

* 🔐 Employer Login
* 📝 Employer Registration
* ➕ Post new jobs
* 📋 View posted jobs
* 👥 View applications
* 📊 Manage job listings
* 🌙 Dark / ☀️ Light theme

### 🎨 UI

* Modern Java Swing interface
* Dark mode by default
* Light/Dark theme switcher
* Rounded text fields
* Rounded buttons
* Glass-style panels
* Blue primary buttons
* Custom fonts
* Responsive layouts
* Consistent spacing and typography

---

# 🛠️ Technologies Used

| Technology      | Purpose                 |
| --------------- | ----------------------- |
| Java            | Application development |
| Java Swing      | GUI                     |
| JDBC            | Database connectivity   |
| MySQL / MariaDB | Database                |
| SQL             | Database operations     |
| Git             | Version control         |

---

# 📋 Requirements

Before running the project, make sure you have:

* **Java JDK 17 or newer**
* **MySQL or MariaDB**
* Git *(optional)*
* Java-compatible IDE *(optional)*

Recommended:

```text
Java 17+
MySQL 8+
MariaDB 10+
```

> ☕ **Important:** You need the **JDK**, not only the JRE.

Check Java:

```bash
java -version
```

Check the Java compiler:

```bash
javac -version
```

You should get something similar to:

```text
java version "17.x.x"
javac 17.x.x
```

---

# 📁 Project Structure

```text
getHired/
│
├── src/
│   │
│   ├── dao/
│   │   ├── UserDAO.java
│   │   ├── JobDAO.java
│   │   └── ApplicationDAO.java
│   │
│   ├── model/
│   │   ├── User.java
│   │   ├── Job.java
│   │   └── Application.java
│   │
│   ├── ui/
│   │   ├── LoginPage.java
│   │   ├── SignupPage.java
│   │   ├── EmployeeDashboard.java
│   │   ├── EmployerDashboard.java
│   │   ├── SearchJobForm.java
│   │   ├── PostJobForm.java
│   │   ├── ApplyJobForm.java
│   │   ├── RoundedTextField.java
│   │   ├── RoundedPasswordField.java
│   │   ├── GlassPanel.java
│   │   └── BackgroundPanel.java
│   │
│   └── util/
│       ├── Utils.java
│       ├── Theme.java
│       └── UI.java
│
├── resources/
│   └── db.properties
│
├── database/
│   └── jobportal.sql
│
├── README.md
└── ...
```

---

# 🗄️ Database Setup

The application uses a MySQL/MariaDB database called:

```text
job_portal
```

## Step 1 — Start MySQL/MariaDB

### Windows

If you're using XAMPP:

1. Open **XAMPP Control Panel**
2. Start **MySQL**
3. Make sure MySQL shows:

```text
Running
```

### Linux

For MariaDB:

```bash
sudo systemctl start mariadb
```

Enable it at startup:

```bash
sudo systemctl enable mariadb
```

Check status:

```bash
sudo systemctl status mariadb
```

### macOS

If installed with Homebrew:

```bash
brew services start mariadb
```

Check:

```bash
brew services list
```

---

# 🐬 Open MySQL / MariaDB

## Windows

Open Command Prompt or PowerShell:

```bash
mysql -u root -p
```

Enter your MySQL password.

If you are using XAMPP and root has no password:

```bash
mysql -u root
```

---

## Linux

For MariaDB on Arch Linux:

```bash
sudo mariadb
```

Or:

```bash
mysql -u root -p
```

---

## macOS

```bash
mysql -u root -p
```

---

# 🗃️ Create the Database

Inside MySQL/MariaDB:

```sql
CREATE DATABASE job_portal;
```

Select it:

```sql
USE job_portal;
```

---

# 📥 Import the Database

If your project contains:

```text
database/jobportal.sql
```

you can import it from the terminal.

### Windows

```bash
mysql -u root -p job_portal < database/jobportal.sql
```

### Linux

```bash
mysql -u root -p job_portal < database/jobportal.sql
```

For MariaDB:

```bash
sudo mariadb job_portal < database/jobportal.sql
```

### macOS

```bash
mysql -u root -p job_portal < database/jobportal.sql
```

---

# 🔍 Check the Database

Open MySQL:

```bash
mysql -u root -p
```

Then:

```sql
SHOW DATABASES;
```

You should see:

```text
job_portal
```

Select it:

```sql
USE job_portal;
```

Check tables:

```sql
SHOW TABLES;
```

You should see tables similar to:

```text
users
jobs
applications
```

Check users:

```sql
SELECT * FROM users;
```

Check jobs:

```sql
SELECT * FROM jobs;
```

---

# ⚙️ Configure Database Connection

Open:

```text
resources/db.properties
```

Example:

```properties
db.url=jdbc:mysql://localhost:3306/job_portal
db.username=root
db.password=YOUR_PASSWORD
```

Replace:

```text
YOUR_PASSWORD
```

with your MySQL/MariaDB password.

### Example

```properties
db.url=jdbc:mysql://localhost:3306/job_portal
db.username=root
db.password=123456
```

> ⚠️ Do not upload your real database password to GitHub.

---

# 🪟 Running on Windows 11

## Option 1 — Using an IDE

You can use:

* IntelliJ IDEA
* Eclipse
* VS Code
* NetBeans

Open the project folder.

Make sure the project uses your installed JDK.

Then run:

```text
Main.java
```

---

## Option 2 — Using Terminal

Open PowerShell or Command Prompt in the project directory.

Compile:

```bash
javac -d out -cp "lib/*" $(Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName })
```

Then run:

```bash
java -cp "out;lib/*" Main
```

> The exact command can vary depending on your project layout and JDBC driver location.

---

# 🐧 Running on Linux

Install Java.

### Arch Linux

```bash
sudo pacman -S jdk17-openjdk
```

Check:

```bash
java -version
```

Then start MariaDB:

```bash
sudo systemctl start mariadb
```

Compile the project:

```bash
mkdir -p out
javac -d out -cp "lib/*" $(find src -name "*.java")
```

Run:

```bash
java -cp "out:lib/*" Main
```

### Ubuntu / Debian

Install Java:

```bash
sudo apt update
sudo apt install openjdk-17-jdk
```

Then:

```bash
java -version
```

Start MariaDB:

```bash
sudo systemctl start mariadb
```

Compile:

```bash
mkdir -p out
javac -d out -cp "lib/*" $(find src -name "*.java")
```

Run:

```bash
java -cp "out:lib/*" Main
```

---

# 🍎 Running on macOS

Install Java using Homebrew:

```bash
brew install openjdk@17
```

Check:

```bash
java -version
```

Start MariaDB:

```bash
brew services start mariadb
```

Compile:

```bash
mkdir -p out
javac -d out -cp "lib/*" $(find src -name "*.java")
```

Run:

```bash
java -cp "out:lib/*" Main
```

---

# 🔌 JDBC Driver

The application requires the **MySQL Connector/J** JDBC driver.

The project should contain something similar to:

```text
lib/
└── mysql-connector-j-*.jar
```

If the driver is missing, you may get:

```text
ClassNotFoundException:
com.mysql.cj.jdbc.Driver
```

Make sure the JDBC `.jar` is included in the project's classpath.

---

# 🚀 Quick Start

If everything is already configured, the basic process is:

```text
1. Install Java
       ↓
2. Install MySQL/MariaDB
       ↓
3. Start database server
       ↓
4. Create job_portal database
       ↓
5. Import jobportal.sql
       ↓
6. Configure db.properties
       ↓
7. Add JDBC driver
       ↓
8. Compile project
       ↓
9. Run Main.java
       ↓
10. 🎉 getHired starts
```

---

# 👤 Demo Accounts

You can create accounts using the Sign Up screen.

Example employee:

```text
Email:
student@gmail.com

Password:
123456

Role:
employee
```

Example employer:

```text
Email:
employer@gmail.com

Password:
123456

Role:
employer
```

> Change these credentials if your database already contains different demo users.

---

# 💼 Demo Jobs

The project can contain sample jobs such as:

```text
Java Developer
Junior Software Developer
Backend Developer
Frontend Developer
Full Stack Developer
Database Developer
Data Analyst
UI/UX Designer
Software Testing Intern
DevOps Engineer
Python Developer
Technical Support Engineer
Android Developer
Cloud Engineer
HR Executive
```

When the employee opens the job-search page **without entering anything into the search box**, all currently available jobs should be displayed.

Expired jobs can be filtered using:

```sql
WHERE last_date >= CURDATE()
```

---

# 🔎 Job Search Logic

When the search field is empty:

```text
Search box
    ↓
Empty
    ↓
Show all available jobs
```

When the employee searches:

```text
"Java"
    ↓
Search title
    ↓
Search skills
    ↓
Search qualifications
    ↓
Search company information
    ↓
Display matching jobs
```

When the search field is cleared:

```text
Search box empty
       ↓
All available jobs appear again
```

---

# 🧑‍💻 Database ID System

The project uses automatically generated IDs.

For example:

```sql
id INT AUTO_INCREMENT PRIMARY KEY
```

Therefore, you **do not manually assign user IDs**.

Example:

```text
User 1 → ID 1
User 2 → ID 2
User 3 → ID 3
User 4 → ID 4
...
```

When a new employee or employer registers, MariaDB automatically generates the next ID.

The employer ID used when posting a job should come from the **currently logged-in user**, rather than being hard-coded.

---

# 🧩 Architecture

The project follows a simple layered structure.

```text
┌──────────────────────────────┐
│          UI Layer            │
│       Java Swing GUI         │
└──────────────┬───────────────┘
               │
               ↓
┌──────────────────────────────┐
│         Model Layer          │
│     User / Job / Application │
└──────────────┬───────────────┘
               │
               ↓
┌──────────────────────────────┐
│          DAO Layer           │
│      Database Operations     │
└──────────────┬───────────────┘
               │
               ↓
┌──────────────────────────────┐
│       MySQL / MariaDB        │
└──────────────────────────────┘
```

---

# 🐛 Troubleshooting

## `mysql: command not found`

Install MySQL/MariaDB and make sure its executable is available in your PATH.

Linux Arch:

```bash
sudo pacman -S mariadb
```

---

## `Connection refused`

Make sure the database server is running.

Linux:

```bash
sudo systemctl status mariadb
```

Start it:

```bash
sudo systemctl start mariadb
```

---

## `Access denied for user 'root'`

Your username/password is incorrect.

Check:

```text
resources/db.properties
```

and make sure the credentials match your database installation.

---

## `Unknown database 'job_portal'`

Create it:

```sql
CREATE DATABASE job_portal;
```

Then import your SQL file.

---

## `Table doesn't exist`

Make sure the SQL database has been imported:

```bash
mysql -u root -p job_portal < database/jobportal.sql
```

Then:

```sql
USE job_portal;
SHOW TABLES;
```

---

## `ClassNotFoundException: com.mysql.cj.jdbc.Driver`

The MySQL JDBC driver is missing from the classpath.

Make sure the Connector/J `.jar` is available in:

```text
lib/
```

and included when compiling/running.

---

## `Could not find or load main class`

Make sure you are running from the correct output directory/classpath.

For example:

```bash
java -cp "out:lib/*" Main
```

Linux/macOS use `:`.

Windows uses `;`:

```bash
java -cp "out;lib/*" Main
```

---

# 🎨 UI Theme

The application uses a modern dark theme by default.

Main design elements include:

* 🌑 Dark background
* 🔵 Blue accent buttons
* 🪟 Glass-style panels
* ⭕ Rounded input fields
* 🔘 Rounded buttons
* ✨ Subtle borders
* 🌓 Dark/Light mode switch
* 🔤 Custom typography

The UI is designed to keep the application modern while remaining simple enough for a Java Swing college project.

---

# 🔐 Security Note

This project is intended as an educational/college project.

For a production application, additional security should be implemented, including:

* Password hashing
* Prepared statements everywhere
* Strong authentication
* Session management
* Input sanitization
* Secure database credentials
* Role-based authorization
* HTTPS/API security

Never commit real database passwords or private credentials to Git.

---

# 🧪 Testing Checklist

Before demonstrating the project, test:

### Employee

* [ ] Employee can register
* [ ] Employee can login
* [ ] Available jobs appear automatically
* [ ] Search works
* [ ] Search can be cleared
* [ ] Job details open correctly
* [ ] Employee can apply
* [ ] Application appears in history

### Employer

* [ ] Employer can register
* [ ] Employer can login
* [ ] Employer can post a job
* [ ] Posted job appears in available jobs
* [ ] Employer can view applications
* [ ] Correct employer ID is stored

### UI

* [ ] Dark mode works
* [ ] Light mode works
* [ ] Text fields have rounded corners
* [ ] Buttons work
* [ ] No components overlap
* [ ] Database connection works

---

# 🎓 College Demonstration Flow

For a quick demonstration:

```text
Start getHired
      ↓
Login as Employee
      ↓
Open Available Jobs
      ↓
Show all jobs
      ↓
Search "Java"
      ↓
Open Java Developer
      ↓
Apply
      ↓
Logout
      ↓
Login as Employer
      ↓
Open Applications
      ↓
Show received application
```

This demonstrates the main functionality without needing to create everything during the presentation.

---

# 📌 Future Improvements

Possible future features:

* 🔔 Job notifications
* 📧 Email notifications
* 📄 Resume upload
* 🖼️ Company logos
* ⭐ Save/bookmark jobs
* 📊 Employer analytics
* 🔐 Password hashing
* 👤 User profile management
* 🏷️ Job categories
* 💰 Salary filters
* 📍 Location filters
* 📱 Mobile version
* 🌐 Web version
* ☁️ Cloud database

---

# 🤝 Contributing

This is primarily an educational project, but improvements and suggestions are welcome.

If you want to modify the project:

```bash
git clone <repository-url>
cd getHired
```

Create your changes, test them, and commit:

```bash
git add .
git commit -m "Improve job portal UI"
git push
```

---

# 📜 License

This project is intended for educational and academic purposes.

You are free to modify it for learning and college project work.

---

# 👨‍💻 Project

## getHired

### *Find opportunities. Build careers. Get Hired.*

> **"It works on my machine."**
> — Every developer five minutes before the presentation. 💀

---

### ☕ Final Developer Wisdom

```text
No bugs were harmed in the making of this project.

Some were simply renamed as "features".
```

**Made with Java ☕ + Swing 🖥️ + SQL 🗄️ + questionable amounts of debugging 😭**
git add README.md