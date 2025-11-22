package org.example.springdata.service;

import org.example.springdata.bean.Articles;

import java.util.List;

/**
 * @Author：方德松
 * @Package：org.example.springdata.service
 * @Project：Springdata
 * @name：ArticleService
 * @Date：2024/12/17 15:46
 * @Filename：ArticleService
 */
public interface ArticleService {


    void publish(Articles articles);

    List<Articles> selectArticles();
}
