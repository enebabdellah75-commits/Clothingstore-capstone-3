
package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Category;
import org.yearup.models.Product;
import org.yearup.service.CategoryService;
import org.yearup.service.ProductService;

import java.util.List;

// Makes this class a REST controller
@RestController

// Sets the base URL for category requests
@RequestMapping("categories")

// Allows requests from the frontend application
@CrossOrigin
public class CategoriesController
{
    // Services used to handle category and product operations
    private final CategoryService categoryService;
    private final ProductService productService;

    // Constructor injection: Spring provides the required services
    public CategoriesController(CategoryService categoryService, ProductService productService)
    {
        this.categoryService = categoryService;
        this.productService = productService;
    }

    // GET /categories
    // Allows anyone to retrieve all categories
    @GetMapping("")
    @PreAuthorize("permitAll()")
    public List<Category> getAll()
    {
        // Calls CategoryService to retrieve all categories
        return categoryService.getAllCategories();
    }

    // GET /categories/{id}
// Retrieves one category using its ID
    @GetMapping("{id}")
    @PreAuthorize("permitAll()")
    public Category getById(@PathVariable int id)
    {
        // Find the category using its ID
        Category category = categoryService.getById(id);

        // If the category does not exist, return 404 Not Found
        if (category == null)
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        // Return the category if it exists
        return category;
    }

    // GET /categories/{categoryId}/products
    // Retrieves all products belonging to a specific category
    @GetMapping("{categoryId}/products")
    @PreAuthorize("permitAll()")
    public List<Product> getProductsById(@PathVariable int categoryId)
    {
        // Calls ProductService to retrieve products by category ID
        return productService.listByCategoryId(categoryId);
    }

    // POST /categories
    // Only ADMIN users are allowed to create categories
    @PostMapping("")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<Category> addCategory(@RequestBody Category category)
    {
        // Saves the new category through CategoryService
        Category saved = categoryService.create(category);

        // Returns the saved category with HTTP 201 Created
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT /categories/{id}
    // Only ADMIN users are allowed to update categories
    @PutMapping("{id}")
    @PreAuthorize("hasRole('admin')")
    public Category updateCategory(@PathVariable int id, @RequestBody Category category)
    {
        // Updates the category using its ID
        return categoryService.update(id, category);
    }

    // DELETE /categories/{id}
    // Only ADMIN users are allowed to delete categories
    @DeleteMapping("{id}")
    @PreAuthorize("hasRole('admin')")
    public ResponseEntity<Void> deleteCategory(@PathVariable int id)
    {
        // Deletes the category using its ID
        categoryService.delete(id);

        // Returns HTTP 204 No Content after successful deletion
        return ResponseEntity.noContent().build();
    }
}
