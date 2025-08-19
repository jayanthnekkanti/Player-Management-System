# Player Management System (Servlet + Hibernate)

A Java-based web application built using **Servlets**, **JSP**, **Hibernate**, and **MySQL** for managing players.  
The system supports basic CRUD (Create, Read, Update, Delete) operations for player records, providing a simple interface to handle player data.  

This project was developed as part of a **Java Full Stack Internship**.

---

## 🚀 Features
- Add new players with details.  
- Update existing player information.  
- Delete players from the system.  
- View all players in a list.  
- Implements **MVC architecture** using Servlets + JSP.  
- Database persistence handled with **Hibernate ORM**.  

---

## 🛠️ Technologies & Dependencies

### Backend
- **Java 8+**
- **Servlet API**
- **Hibernate ORM**
- **JDBC**

### Frontend
- **HTML5, CSS3, JavaScript**
- **JSP**

### Database
- **MySQL 5.7+**

### Tools & Build
- **Eclipse IDE (Enterprise Edition)**  
- **Apache Tomcat 9+**  
- **Maven** (for dependency management)  

---

## 📂 Project Structure
src/main/java → Servlets, DAO, Hibernate Entities
src/main/webapp → JSP pages, CSS, JS, static resources
WEB-INF/web.xml → Deployment descriptor
hibernate.cfg.xml → Hibernate configuration
pom.xml → Maven dependencies

2. Import into Eclipse
Open Eclipse IDE (Enterprise Edition).
Go to File > Import > Existing Maven Projects.
Select the cloned project folder.
Eclipse will auto-download Maven dependencies.

3. Configure Database
Create a MySQL database:
i. CREATE DATABASE player_management;
ii. Update hibernate.cfg.xml with your database details:
   <property name="hibernate.connection.url">jdbc:mysql://localhost:3306/player_management</property>
   <property name="hibernate.connection.username">root</property>
   <property name="hibernate.connection.password">your_password</property>

4. Run the Project
Right-click the project in Eclipse.
Select Run As > Run on Server.
Before choosing Apache Tomcat server download the apache tomcar server of version 9 Choose Apache Tomcat server version 9 while adding it to the server Run manually it goes to the web browser
or 
Choose Apache Tomcat.
Open in browser: http://localhost:8080/PlayerManagementSystem
