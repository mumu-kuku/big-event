package com.mumu.service;

import com.mumu.pojo.Article;
import com.mumu.pojo.PageBean;

public interface ArticleService {

    void add(Article article);

    PageBean<Article> list(Integer pageNum, Integer pageSize, Integer categoryId, String state);
}
