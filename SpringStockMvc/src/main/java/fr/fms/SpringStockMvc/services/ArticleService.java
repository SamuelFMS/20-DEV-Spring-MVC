package fr.fms.SpringStockMvc.services;

import fr.fms.SpringStockMvc.dao.ArticleRepository;
import fr.fms.SpringStockMvc.dao.CategoryRepository;
import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.entities.Category;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service @RequiredArgsConstructor
public class ArticleService {
    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;

    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

    public Page<Article> getArticlesByPage(int page, int pageSize) {
        return articleRepository.findAll(PageRequest.of(page, pageSize, Sort.by("id")));
    }

    public Page<Article> searchArticles(String keyword, int page, int pageSize) {
        return articleRepository.findByNameContains(keyword, PageRequest.of(page, pageSize, Sort.by("id")));
    }

    public Page<Article> searchArticlesByCategoryId(String keyword,String categoryId, int page, int pageSize) {
        if(!categoryId.isEmpty()){
            System.out.println(categoryId);
            Long categoryLongId = Long.valueOf(categoryId);
            System.out.println(categoryLongId);
            Category category = categoryRepository.findById(categoryLongId).orElse(null);
            if(category != null){
                return articleRepository.findByNameContainsAndCategory(keyword, category, PageRequest.of(page, pageSize, Sort.by("id")));
            }
        }
        return articleRepository.findByNameContains(keyword, PageRequest.of(page, pageSize, Sort.by("id")));
    }

    public void deleteArticle(long id) {
        articleRepository.deleteById(id);
    }

    public void saveArticle(Article article) {
        articleRepository.save(article);
    }

    public Article getArticleById(long id) {
        return articleRepository.findById(id).orElse(null);
    }

    public List<Article> findByIds(List<Long> ids) {
        return articleRepository.findAllByIdIn(ids, Sort.by("id"));
    }
}
