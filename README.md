<p align="center">
  <img src="images/banner.svg" alt="AUS Social: a private community platform for AUS students. Shooting stars land on a constellation in the shape of the campus map, lighting up the library, the main building, NAB and more." width="100%">
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-000000?style=for-the-badge&amp;logo=openjdk&amp;logoColor=9fd8ff" alt="Java">
  <img src="https://img.shields.io/badge/Jakarta%20Servlets-000000?style=for-the-badge" alt="Jakarta Servlets">
  <img src="https://img.shields.io/badge/Tomcat-000000?style=for-the-badge&amp;logo=apachetomcat&amp;logoColor=9fd8ff" alt="Tomcat">
  <img src="https://img.shields.io/badge/MySQL-000000?style=for-the-badge&amp;logo=mysql&amp;logoColor=9fd8ff" alt="MySQL">
  <img src="https://img.shields.io/badge/JavaScript-000000?style=for-the-badge&amp;logo=javascript&amp;logoColor=9fd8ff" alt="JavaScript">
  <img src="https://img.shields.io/badge/Bootstrap-000000?style=for-the-badge&amp;logo=bootstrap&amp;logoColor=9fd8ff" alt="Bootstrap">
</p>

AUS Social is a private community platform for students at the American University of Sharjah. It brings announcements, events, questions, marketplace posts and student profiles together in one responsive web app.

It is the final project for CMP 257 Web Application Programming. The backend uses Jakarta Servlets, JDBC and MySQL, and the frontend uses HTML, CSS, JavaScript and Bootstrap 5.

The video demo is in [Demo.zip](AUSSocial/Demo.zip).

<p align="center">
  <img src="images/streak.svg" alt="" width="100%">
</p>

## Features

- **Feed:** announcements, events, items for sale, questions and other posts, with the newest first. Each one shows how long ago it was posted.
- **Likes:** like or unlike a post, and the count updates in place
- **Create a post:** the form changes with the category. Selling asks for a price, and an event asks for a date, time, location and building. A preview updates as you type, and tags are added as chips.
- **Announcements:** a page with only the announcements
- **Campus map:** click one of 15 buildings to see its events, or to start creating a new one
- **Profiles:** edit your bio, preview a new profile picture and see your own posts
- **User search:** results appear as you type. Each search cancels the one before it, so old results never replace new ones.
- **Accounts:** the sign-up form only accepts `@aus.edu` emails, and passwords are stored as SHA-256 hashes. You have to be logged in to create, like or delete a post, and only its owner can delete it.

The banner above uses the same building positions as the campus map.

## Outline

### Pages

- [index.html](AUSSocial/src/main/webapp/index.html): the main feed
- [create.html](AUSSocial/src/main/webapp/create.html): the post form and its live preview
- [announcements.html](AUSSocial/src/main/webapp/announcements.html): the announcements feed
- [map.html](AUSSocial/src/main/webapp/map.html): the interactive campus map
- [profile.html](AUSSocial/src/main/webapp/profile.html): the user's profile

All pages share a sidebar on large screens, a bottom bar on medium screens and a menu on phones.

### JavaScript

- [HomeScript.js](AUSSocial/src/main/webapp/JS/HomeScript.js): shows the feed page by page, with likes and deletion
- [CreateScript.js](AUSSocial/src/main/webapp/JS/CreateScript.js): the changing form, tag chips and preview
- [AnnouncementScript.js](AUSSocial/src/main/webapp/JS/AnnouncementScript.js): shows the announcements
- [MapScript.js](AUSSocial/src/main/webapp/JS/MapScript.js): the clickable buildings and their events
- [ProfileScript.js](AUSSocial/src/main/webapp/JS/ProfileScript.js): bio editing and the user's posts
- [SearchScript.js](AUSSocial/src/main/webapp/JS/SearchScript.js): live user search
- [FormScript.js](AUSSocial/src/main/webapp/JS/FormScript.js): the login and sign-up form

### Servlets

- **Authentication**
  - [SignupServlet](AUSSocial/src/main/java/SignupServlet.java): creates a user
  - [LoginServlet](AUSSocial/src/main/java/LoginServlet.java): checks the email and password, then starts a session
  - [LogoutServlet](AUSSocial/src/main/java/LogoutServlet.java): ends the session
  - [WhoAmIServlet](AUSSocial/src/main/java/WhoAmIServlet.java): returns the current user
- **Posts**
  - [CreatePostServlet](AUSSocial/src/main/java/CreatePostServlet.java): adds a post
  - [FeedServlet](AUSSocial/src/main/java/FeedServlet.java): returns the full feed as JSON
  - [AnnouncementsServlet](AUSSocial/src/main/java/AnnouncementsServlet.java): returns only the announcements
  - [MyPostsServlet](AUSSocial/src/main/java/MyPostsServlet.java): returns the current user's posts
  - [DeletePostServlet](AUSSocial/src/main/java/DeletePostServlet.java): deletes a post after checking its owner
  - [LikePostServlet](AUSSocial/src/main/java/LikePostServlet.java): adds or removes a like and updates the count
- **Users**
  - [UserSearchServlet](AUSSocial/src/main/java/UserSearchServlet.java): searches by username
  - [UpdateBioServlet](AUSSocial/src/main/java/UpdateBioServlet.java): updates the bio

## Database

[mySQLDatabase.sql](mySQLDatabase.sql) creates the `webproject` database, with three tables and some made-up sample data.

### users

| Field | Type | Notes |
| --- | --- | --- |
| id | INT | Primary key, auto-increment |
| username | VARCHAR(50) | Required |
| email | VARCHAR(100) | Required, unique |
| password_hash | VARCHAR(255) | Required, SHA-256 |
| bio | TEXT | Optional |
| created_at | TIMESTAMP | Defaults to now |

### posts

| Field | Type | Notes |
| --- | --- | --- |
| id | BIGINT | Primary key, auto-increment |
| user_id | INT | Required, links to users(id) |
| title | VARCHAR(150) | Required |
| body | TEXT | Required |
| category | VARCHAR(20) | Announcement, Event, Question, Sell or Other |
| price | DECIMAL(10,2) | Optional |
| event_date | DATE | Optional |
| event_time | TIME | Optional |
| location | VARCHAR(100) | Optional |
| building | VARCHAR(100) | Optional |
| tags | TEXT | Optional |
| created_at | TIMESTAMP | Defaults to now |
| like_count | INT | Number of likes, 0 by default |

### post_likes

The primary key is `user_id` and `post_id` together, so a user can only like a post once.

| Field | Type | Notes |
| --- | --- | --- |
| user_id | INT | Links to users(id) |
| post_id | BIGINT | Links to posts(id) |
| created_at | TIMESTAMP | Defaults to now |

## Running the app

The project uses Java 21, Apache Tomcat 10.1, MySQL 8.0 and MySQL Connector/J, and is set up for Eclipse.

1. Import [mySQLDatabase.sql](mySQLDatabase.sql) into MySQL.
2. Import the [AUSSocial](AUSSocial) folder into Eclipse as an existing project.
3. Point the Connector/J entry in the build path to your own copy of the jar, and put the same jar in Tomcat's `lib` folder.
4. In Tomcat's run configuration, open the Environment tab and add `AUSSOCIAL_DB_USER` and `AUSSOCIAL_DB_PASSWORD` with your MySQL username and password. [DBConnection.java](AUSSocial/src/main/java/DBConnection.java) reads them.
5. Run the project on Tomcat and open `http://localhost:8080/AUSSocial/index.html`.
6. Sign up, or log in as `sample.student1@aus.edu` with the password `sample1234`.

## References

ChatGPT was used to assist with servlet implementation, Fetch API usage and frontend styling. Comments were added where appropriate.

<p align="center">
  <img src="images/meteor-shower.svg" alt="Shooting stars fall towards the horizon and burn up in a thin blue atmosphere" width="100%">
</p>
