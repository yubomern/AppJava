package com.example.demo.service;

import com.example.demo.dtos.category.CreateCategoryDto;
import com.example.demo.dtos.category.UpdateCategoryDto;
import com.example.demo.models.Category;

import java.util.List;

public interface ICategoryService {
    Category createCategory(CreateCategoryDto createCategoryDto);

    Category updateCategory(UpdateCategoryDto updateCategoryDto, Long id);

    List<Category> getAllCategorys();

    Category getCategoryById(Long id);
}
