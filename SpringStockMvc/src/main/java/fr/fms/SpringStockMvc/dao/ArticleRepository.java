package fr.fms.SpringStockMvc.dao;

import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.entities.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    Page<Article> findByNameContains(String keyword, Pageable pageable);
    Page<Article> findByNameContainsAndCategory(String keyword, Category category, Pageable pageable);
    List<Article> findAllByIdIn(Collection<Long> ids, Sort sort);
}
