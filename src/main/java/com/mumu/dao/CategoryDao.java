package com.mumu.dao;

import com.mumu.pojo.Category;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public interface CategoryDao {

    void add(Category category);

    List<Category> selectByUserId(Integer userId);

    Category selectById(Integer id);

    void update(Integer id, String categoryName, String categoryAlias, Integer userId);

    void delete(Integer id, Integer userId);
}
