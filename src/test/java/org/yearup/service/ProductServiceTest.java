package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductServiceTest
{
    // Mock repository so we can test without connecting to the database
    private ProductRepository productRepository;

    // Service we want to test
    private ProductService productService;

    // Runs before each test
    @BeforeEach
    public void setUp()
    {
        // Creates a fake repository
        productRepository = mock(ProductRepository.class);

        // Gives the fake repository to ProductService
        productService = new ProductService(productRepository);
    }

    // Tests that search returns both featured and non-featured products
    @Test
    public void search_shouldReturnFeaturedAndNonFeaturedProducts()
    {
        // Arrange: Create two products
        Product featuredProduct = new Product(
                1, "Featured Hoodie", new BigDecimal("50.00"),
                1, "Hoodie", "Tops", 10, true, "hoodie.jpg");

        Product regularProduct = new Product(
                2, "Regular T-Shirt", new BigDecimal("20.00"),
                1, "T-Shirt", "Tops", 15, false, "shirt.jpg");

        // Tell the fake repository to return both products
        when(productRepository.findAll())
                .thenReturn(List.of(featuredProduct, regularProduct));

        // Act: Search without filters
        List<Product> results = productService.search(null, null, null, null);

        // Assert: Both products should be returned
        assertEquals(2, results.size());
    }
    // Tests that search returns only products in the selected category
    @Test
    public void search_shouldReturnProductsFromSelectedCategory()
    {
        // Arrange: Create products from two different categories
        Product hoodie = new Product(
                1, "Hoodie", new BigDecimal("50.00"),
                1, "Warm hoodie", "Tops", 10, true, "hoodie.jpg");

        Product jeans = new Product(
                2, "Jeans", new BigDecimal("40.00"),
                2, "Blue jeans", "Bottoms", 15, false, "jeans.jpg");

        // Tell the repository to return only category 1 products
        when(productRepository.findByCategoryId(1))
                .thenReturn(List.of(hoodie));

        // Act: Search for category 1
        List<Product> results = productService.search(1, null, null, null);

        // Assert: Only the hoodie should be returned
        assertEquals(1, results.size());
        assertEquals("Hoodie", results.get(0).getName());
    }
    // Tests that search returns products within the selected price range
    @Test
    public void search_shouldReturnProductsWithinPriceRange()
    {
        // Arrange: Create three products with different prices
        Product cheapProduct = new Product(
                1, "Basic T-Shirt", new BigDecimal("10.00"),
                1, "Basic shirt", "Tops", 10, true, "shirt.jpg");

        Product middleProduct = new Product(
                2, "Hoodie", new BigDecimal("50.00"),
                1, "Warm hoodie", "Tops", 10, false, "hoodie.jpg");

        Product expensiveProduct = new Product(
                3, "Designer Jacket", new BigDecimal("100.00"),
                1, "Designer jacket", "Tops", 5, true, "jacket.jpg");

        // Tell the repository to return all three products
        when(productRepository.findAll())
                .thenReturn(List.of(cheapProduct, middleProduct, expensiveProduct));

        // Act: Search for products between $20 and $60
        List<Product> results = productService.search(
                null, new BigDecimal("20.00"), new BigDecimal("60.00"), null);

        // Assert: Only the $50 hoodie should be returned
        assertEquals(1, results.size());
        assertEquals("Hoodie", results.get(0).getName());
    }
    // Tests that search returns products from the selected subcategory
    @Test
    public void search_shouldReturnProductsFromSelectedSubCategory()
    {
        // Arrange: Create products from different subcategories
        Product hoodie = new Product(
                1, "Classic Hoodie", new BigDecimal("50.00"),
                1, "Warm hoodie", "Hoodies", 10, true, "hoodie.jpg");

        Product shirt = new Product(
                2, "Basic T-Shirt", new BigDecimal("20.00"),
                1, "Cotton shirt", "T-Shirts", 15, false, "shirt.jpg");

        // Tell the repository to return both products
        when(productRepository.findAll())
                .thenReturn(List.of(hoodie, shirt));

        // Act: Search for products in the Hoodies subcategory
        List<Product> results = productService.search(
                null, null, null, "Hoodies");

        // Assert: Only the hoodie should be returned
        assertEquals(1, results.size());
        assertEquals("Classic Hoodie", results.get(0).getName());
    }
    // Tests that updating a product also updates its stock quantity
    @Test
    public void update_shouldSaveUpdatedProductStock()
    {
        // Arrange: Create the existing product
        Product existingProduct = new Product(
                1, "Classic Hoodie", new BigDecimal("50.00"),
                1, "Warm hoodie", "Hoodies", 10, true, "hoodie.jpg");

        // Create a product with the new stock quantity
        Product updatedProduct = new Product(
                1, "Classic Hoodie", new BigDecimal("50.00"),
                1, "Warm hoodie", "Hoodies", 25, true, "hoodie.jpg");

        // Tell the repository to return the existing product
        when(productRepository.findById(1))
                .thenReturn(java.util.Optional.of(existingProduct));

        // Tell the repository to return the saved product
        when(productRepository.save(existingProduct))
                .thenReturn(existingProduct);

        // Act: Update the product
        Product result = productService.update(1, updatedProduct);

        // Assert: The stock quantity should be updated to 25
        assertEquals(25, result.getStock());
    }
}