# E-Commerce Project

This is a Simple e-commerce application consisting of a Spring Boot backend and a React frontend.

## Project Structure

- **ecom-proj**: Backend application built with Spring Boot and PostgreSQL.
- **ecom-frontend**: Frontend application built with React, Vite, and Bootstrap.

## Prerequisites

- **Java JDK**: Version 25 (as configured in `pom.xml`)
- **Node.js**: Latest LTS version recommended
- **PostgreSQL**: Database server

## Getting Started

### 1. Database Setup

Ensure your PostgreSQL server is running and create a database.
Create an env file named `.env` in the root directory with the following content:

```
DB_URL=jdbc:your_database_url (example: jdbc:postgresql://localhost:5432/your_database_name)
DB_USERNAME=your_username
DB_PASSWORD=your_password
```

### 2. Backend Setup (`ecom-proj`)

Navigate to the backend directory and run the Spring Boot application:

```bash
cd ecom-proj
# On Windows
mvnw.cmd spring-boot:run
# On macOS/Linux
./mvnw spring-boot:run
```

The backend server will start at http://localhost:8080.

### 3. Frontend Setup (ecom-frontend)
Open a new terminal, navigate to the frontend directory, install dependencies, and start the development server:

The frontend application will typically run at http://localhost:5173 (check the terminal output for the exact URL).

Features
Product Management: Add, update, delete, and view products with images.
Search & Filter: Search products by
keyword and filter by categories (Laptop, Headphone, etc.).

Shopping Cart: Add items to the cart, adjust quantities, and checkout.
Theming: Toggle between Light and Dark themes.
