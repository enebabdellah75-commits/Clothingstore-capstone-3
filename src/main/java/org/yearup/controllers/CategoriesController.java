package org.yearup.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.yearup.models.Category;
import org.yearup.models.Product;
import org.yearup.service.CategoryService;
import org.yearup.service.ProductService;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;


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
        // Finds the category by its ID
        return categoryService.getById(id);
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
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Category> addCategory(@RequestBody Category category)
    {
        // Saves the new category through CategoryService
        Category saved = categoryService.create(category);

        // Returns the saved category with HTTP 201 Created
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }




    // add annotation to call this method for a PUT (update) action - the url path must include the categoryId
    // add annotation to ensure that only an ADMIN can call this function
    public Category updateCategory(@PathVariable int id, @RequestBody Category category)
    {
        // update the category by id and return the updated category (200 OK)
        return null;
    }

    // add annotation to call this method for a DELETE action - the url path must include the categoryId
    // add annotation to ensure that only an ADMIN can call this function
    public ResponseEntity<Void> deleteCategory(@PathVariable int id)
    {
        // delete the category
        return null;
    }
}
