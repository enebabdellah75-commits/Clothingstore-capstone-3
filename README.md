
# Clothing Store – Capstone 3

## Project Overview

Clothing Store is an e-commerce web application developed as part of the Year Up United Capstone 3 project.

The application allows customers to browse clothing products, view product categories, and search for products using different filters.

This project focuses on developing and improving the backend REST API using Java and Spring Boot. The API connects to a MySQL database and communicates with the frontend website.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- REST API
- Maven
- JUnit 5
- Mockito
- Insomnia
- Git and GitHub
- IntelliJ IDEA
- JavaScript, HTML, and CSS (frontend)

## Application Screenshots

### Clothing Store Homepage

The homepage displays clothing products and allows users to filter products by category, price range, and color.
<img width="2048" height="1351" alt="clothing-store-homepage" src="https://github.com/user-attachments/assets/4e399c63-2b02-485e-93f3-516d87ed421e" />


## Project Features

### 1. Category Management

Implemented the required category functionality using `CategoriesController` and `CategoryService`.

Features include:

- Retrieve all categories.
- Retrieve a category by ID.
- Retrieve products by category ID.
- Create a new category.
- Update an existing category.
- Delete a category.
- Restrict category creation, updates, and deletion to administrators.
- Return HTTP 404 Not Found when a requested category does not exist.

### 2. Product Search and Filtering

Improved the existing product search functionality.

Users can filter products using:

- Category
- Minimum price
- Maximum price
- Color (using the existing `subCategory` field)

Multiple filters can be combined to narrow down product search results.

### 3. Product Updates

Fixed the product update functionality to ensure that changes to product stock quantities are saved correctly in the database.

## Bugs Fixed

### Bug 1: Product Search Leaves Products Out

**Problem:** Some products were missing from search results even though they existed in the database.

**Solution:** Removed the unnecessary featured-only restriction from the product search logic so both featured and non-featured products can appear in search results.

### Bug 2: Product Edits Don't Fully Save

**Problem:** Updating a product's stock quantity appeared successful, but the new quantity was not saved to the database.

**Solution:** Updated the `ProductService` update method to save the new stock quantity before saving the product.

## API Endpoints

### Categories

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/categories` | Retrieve all categories |
| GET | `/categories/{id}` | Retrieve a category by ID |
| GET | `/categories/{categoryId}/products` | Retrieve products by category |
| POST | `/categories` | Create a category (Admin only) |
| PUT | `/categories/{id}` | Update a category (Admin only) |
| DELETE | `/categories/{id}` | Delete a category (Admin only) |

### Products

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/products` | Retrieve and search products |
| GET | `/products/{id}` | Retrieve a product by ID |
| POST | `/products` | Create a product (Admin only) |
| PUT | `/products/{id}` | Update a product (Admin only) |
| DELETE | `/products/{id}` | Delete a product (Admin only) |

## Product Search Examples

The following requests demonstrate the available search filters:

```http
GET /products
GET /products?cat=1
GET /products?minPrice=25
GET /products?minPrice=25&maxPrice=100
GET /products?cat=1&subCategory=Black
```

## Testing

Unit tests were created using JUnit 5 and Mockito to verify the product search and update functionality.

Testing covers:

- Searching featured and non-featured products.
- Filtering products by category.
- Filtering products by minimum and maximum price.
- Filtering products by subcategory.
- Updating product stock quantities.

The category API endpoints were also tested using Insomnia.

The tests verify that the expected products are returned and that product stock updates are saved correctly.

## Interesting Piece of Code

One important implementation in this project is the `search()` method in `ProductService`.

This method uses Java Stream filtering to apply multiple search conditions to the product list.

```java
public List<Product> search(
        Integer categoryId,
        BigDecimal minPrice,
        BigDecimal maxPrice,
        String subCategory)
{
    List<Product> products = categoryId != null
            ? productRepository.findByCategoryId(categoryId)
            : productRepository.findAll();

    return products.stream()
            .filter(p -> minPrice == null ||
                    p.getPrice().compareTo(minPrice) >= 0)
            .filter(p -> maxPrice == null ||
                    p.getPrice().compareTo(maxPrice) <= 0)
            .filter(p -> subCategory == null ||
                    subCategory.equalsIgnoreCase(p.getSubCategory()))
            .toList();
}
```

**How it works:**

1. Retrieves all products or products belonging to the selected category.
2. Filters products based on the minimum price.
3. Filters products based on the maximum price.
4. Filters products by subcategory.
5. Returns the products that match all selected conditions.

This implementation also addresses the original search bug by allowing both featured and non-featured products to appear in the results.

## Project Structure

The backend follows a layered Spring Boot architecture.

```text
capstone-api-starter
│
├── .github
├── database
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── org.yearup
│   │   │       ├── controllers
│   │   │       ├── models
│   │   │       ├── repository
│   │   │       └── service
│   │   │
│   │   └── resources
│   │
│   └── test
│       └── java
│           └── org.yearup
│               ├── repository
│               └── service
│
├── docs
│   └── images
│       └── clothing-store-homepage.webp
│
├── openapi.yaml
├── pom.xml
└── README.md
```

- **Controllers:** Handle HTTP requests and responses.
- **Services:** Contain application business logic.
- **Repositories:** Handle database operations.
- **Models:** Represent application data and database entities.
- **Tests:** Verify application functionality.

## Running the Project

### Prerequisites

- Java Development Kit (JDK)
- IntelliJ IDEA
- MySQL Server
- MySQL Workbench

### Setup Instructions

1. Clone the repository:

```bash
git clone https://github.com/enebabdellah75-commits/Clothingstore-capstone-3.git
```

2. Open the backend project in IntelliJ IDEA.

3. Create the Clothing Store database by executing the appropriate SQL script inside the `database` folder.

4. Configure the MySQL database connection in:

```text
src/main/resources/application.properties
```

5. Run the Spring Boot application.

6. The backend API will be available at:

```text
http://localhost:8080
```

## API Documentation

Swagger UI can be accessed after starting the application:

http://localhost:8080/swagger-ui/index.html

Swagger provides an interface for exploring and testing the available API endpoints.

## Author

Developed by Eneb Nuri as part of the Year Up United Capstone 3 project.

**Project:** Clothing Store – E-Commerce API
