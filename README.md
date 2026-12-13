# College Management System

Console-based Java application: Student, Faculty and Marks management with a layered architecture
(model, dao, service, util, exception) using JDBC and MySQL.

## Setup
1. Install JDK 17+, Maven and MySQL.
2. Create the database: `mysql -u root -p < schema.sql`
3. Set environment variables (never hardcode the password):
   - `DB_PASS` (required)
   - `DB_USER` (default `root`)
   - `DB_URL`  (default `jdbc:mysql://localhost:3306/cms`)
   In IntelliJ: Run > Edit Configurations > Environment variables.
4. Run: `mvn compile exec:java` (or run `org.example.Main` from IntelliJ).

## Features
- Student and Faculty: add, list, find, update, delete
- Marks: add, view per student, update, delete, report with average and grade
- DAO pattern, PreparedStatement, try-with-resources, custom `DAOException`, input validation
