package com.board.api.mapper;

import com.board.api.model.Category;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CategoryMapper {

    List<Category> selectAllCategories();
}
