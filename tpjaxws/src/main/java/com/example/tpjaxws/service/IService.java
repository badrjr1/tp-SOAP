package com.example.tpjaxws.service;

import com.example.tpjaxws.service.model.Article;

import java.util.List;

public interface IService {
    List<Article> getAll();

    Article save(Article article);

    void deleteById(Long id);

    Article getById(Long id);
}
