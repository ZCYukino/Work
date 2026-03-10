package com.itzc.service;

import com.itzc.pojo.Article;
import com.itzc.pojo.PageBean;

public interface ArticleService {
    //新增文章
    void add(Article article);

    //查询文章
    PageBean<Article> list(Integer pageNum, Integer pageSize, Integer categoryId, String state);

    //更新文章
    void update(Article article);

    //根据id查询文章
    Article findById(Integer id);

    //根据id删除文章
    void deleteById(Integer id);
}
