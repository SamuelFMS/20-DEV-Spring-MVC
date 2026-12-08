package fr.fms.SpringStockMvc.web;

import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.services.ArticleService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller @RequiredArgsConstructor
public class ArticleController {
    private final ArticleService articleService;

    @GetMapping("/index")
    public String index(Model model,
                        @RequestParam(name="page", defaultValue = "0") int page,
                        @RequestParam(name="keyword", defaultValue = "")String keyword) {
        //List<Article> articles = articleService.getAllArticles();
        Page<Article> articles = articleService.searchArticles(keyword, page, 5);
        model.addAttribute("listArticle", articles);
        model.addAttribute("keyword", keyword);
        return "articles"; // Retourne au Dispatcher Servlet le fichier "articles.html"
    }
}
