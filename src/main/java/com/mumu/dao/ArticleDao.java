package com.mumu.dao;

import com.mumu.pojo.Article;

import java.util.List;

public interface ArticleDao {

    void insert(Article article);

    List<Article> list(Integer categoryId, String state, Integer userId);
}
