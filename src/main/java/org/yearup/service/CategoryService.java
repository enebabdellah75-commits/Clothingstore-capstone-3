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



    public Category update(int categoryId, Category category)
    {
        // update category and return the updated category
        return null;
    }

    public void delete(int categoryId)
    {
        // delete category
    }
}
