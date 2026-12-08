package fr.fms.SpringStockMvc.web;

import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.services.ArticleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller @RequiredArgsConstructor
public class ArticleController {
    private final ArticleService articleService;
    @GetMapping("/index")
    public String index(Model model) {
        List<Article> articles = articleService.getAllArticles();
        model.addAttribute("listArticle", articles);
        return "articles"; // Retourne au Dispatcher Servlet le fichier "articles.html"
    }
}
