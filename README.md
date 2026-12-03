# Store Rating Application
Java 17 + Spring Boot + PostgreSQL + React + HttpSession (no JWT).

## Backend
1. Create database: `CREATE DATABASE store_rating_db;`
2. In STS: File > Import > Maven > Existing Maven Projects > select the `backend` folder.
3. Edit `backend/src/main/resources/application.properties` and enter your PostgreSQL password.
4. Run `StoreRatingApplication.java` as Spring Boot App.
5. Backend runs at http://localhost:8080.

Default administrator: admin@example.com / Admin@123

## Frontend
1. Open the `frontend` folder in VS Code.
2. Run `npm install`
3. Run `npm run dev`
4. Open http://localhost:5173.

Keep both servers running. Use localhost for both (not 127.0.0.1).
