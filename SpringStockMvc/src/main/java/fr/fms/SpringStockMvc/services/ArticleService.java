package fr.fms.SpringStockMvc.services;

import fr.fms.SpringStockMvc.dao.ArticleRepository;
import fr.fms.SpringStockMvc.entities.Article;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service @RequiredArgsConstructor
public class ArticleService {
    private final ArticleRepository articleRepository;

    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

    public Page<Article> getArticlesByPage(int page, int pageSize) {
        return articleRepository.findAll(PageRequest.of(page, pageSize, Sort.by("id")));
    }

    public Page<Article> searchArticles(String keyword, int page, int pageSize) {
        return articleRepository.findByNameContains(keyword, PageRequest.of(page, pageSize, Sort.by("id")));
    }

    public void deleteArticle(long id) {
        articleRepository.deleteById(id);
    }

    public void saveArticle(Article article) {
        articleRepository.save(article);
    }
}
