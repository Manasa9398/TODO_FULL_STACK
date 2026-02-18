Title: Full-Stack Todo Application – Pyro Campus Placement Task

Description:
A Full-Stack Todo Application built with React (frontend) and Spring Boot (backend).
Allows users to create, read, update, and delete todos, mark them as complete/incomplete, and view createdAt timestamps.
The UI is colorful with rainbow gradient cards, hover animations, and emojis for a better experience.
<!-- TECHSTACK -->
Frontend(todo-frontend): React, Axios, HTML, CSS

Backend(todo_backend): Spring Boot, H2 Database (or PostgreSQL)

Tools: Maven, Node.js, npm

Version Control: Git & GitHub
<!-- FEATURES -->
1.Add new todo
2.Delete todo
3.Mark todo as complete/incomplete with checkbox
4.Display createdAt timestamp
5.Rainbow gradient background (completed vs pending)
<!-- BACKEND -->
cd backend
mvn clean install
mvn spring-boot:run
=>Backend runs at: http://localhost:8080/api/todos
<!-- <FRONTEND> -->
cd frontend
npm install
npm start
=>Frontend runs at: http://localhost:3000