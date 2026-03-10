package com.board.api.service;

import com.board.api.mapper.CategoryMapper;
import com.board.api.model.Category;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryMapper categoryMapper;

    public List<Category> getAllCategories() {
        return categoryMapper.selectAllCategories();
    }
}
