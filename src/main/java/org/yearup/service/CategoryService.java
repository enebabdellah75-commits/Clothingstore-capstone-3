package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.Category;
import org.yearup.repository.CategoryRepository;

import java.util.List;

@Service
public class CategoryService
{
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository)
    {
        this.categoryRepository = categoryRepository;
    }

    // Retrieves all categories from the database
    public List<Category> getAllCategories()
    {
        // Uses the repository to get all categories
        return categoryRepository.findAll();
    }


    // Retrieves one category using its ID
    public Category getById(int categoryId)
    {
        // Searches the database for the category ID
        return categoryRepository.findById(categoryId).orElse(null);
    }



    // Creates and saves a new category
    public Category create(Category category)
    {
        // Saves the category to the database and returns the saved category
        return categoryRepository.save(category);
    }


    // Updates an existing category
    public Category update(int categoryId, Category category)
    {
        // Sets the category ID to the existing category ID
        category.setCategoryId(categoryId);

        // Saves the updated category and returns it
        return categoryRepository.save(category);
    }

    // Deletes a category using its ID
    public void delete(int categoryId)
    {
        // Removes the category from the database
        categoryRepository.deleteById(categoryId);
    }
}
