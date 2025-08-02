package com.gestionheritage.controller;

import com.gestionheritage.entities.Article;
import com.gestionheritage.service.ArticleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/articles")
public class ArticleController {
    private final ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @GetMapping
    public List<Article> getAll() {
        return articleService.getAllArticles();
    }

    @PostMapping
    public Article save(@RequestBody Article article) {
        return articleService.saveArticle(article);
    }
}
