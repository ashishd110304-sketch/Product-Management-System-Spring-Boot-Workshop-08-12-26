# Product Management System

## Project Overview

The Product Management System is a Full Stack Web Application developed using Spring Boot, React, and MySQL.

This application allows users to manage product information by performing CRUD operations (Create, Read, Update, and Delete).

## Technologies Used

### Backend
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- REST API
- MySQL

### Frontend
- React.js
- HTML
- CSS
- JavaScript
- Axios

### Development Tools
- Eclipse IDE
- MySQL Workbench
- Postman
- VS Code
- Git and GitHub

## Project Features

1. Add new products.
2. View all products.
3. View product details using Product ID.
4. Search products by brand.
5. Update existing product details.
6. Delete products using Product ID.

## Product Details

The application manages the following product information:

- Product ID
- Product Name
- Brand
- Price
- Quantity
- Color
- Description
- Warranty Period
- Manufacture Date

## REST API Endpoints

Base URL: `http://localhost:1122/product`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/create` | Create a new product |
| GET | `/getproducts` | Get all products |
| GET | `/getproduct/{productId}` | Get product by ID |
| GET | `/getproduct/brand/{brand}` | Get products by brand |
| PUT | `/update/{productId}` | Update product details |
| DELETE | `/del/{productId}` | Delete product by ID |
| GET | `/hello` | Check application status |

## Database Configuration

Database: MySQL

Table Name: `productmanagement`

The application uses Spring Data JPA and Hibernate to interact with the MySQL database.

## How to Run the Project

### Backend – Spring Boot

1. Clone or download the project.
2. Open the project in Eclipse IDE.
3. Configure MySQL database credentials in `application.properties`.
4. Run the Spring Boot application.
5. Backend server runs on port `1122`.

### Frontend – React

1. Open the React project in VS Code.
2. Install dependencies:

   `npm install`

3. Start the React application:

   `npm start`

4. Open the application in your browser.

## CRUD Operations

- **Create:** Add new product information.
- **Read:** Display all products or retrieve a product by ID.
- **Update:** Modify existing product information.
- **Delete:** Remove a product from the database.

## Author

Java Full Stack Development Project
