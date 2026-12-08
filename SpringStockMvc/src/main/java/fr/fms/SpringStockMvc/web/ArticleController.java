package fr.fms.SpringStockMvc.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ArticleController {

    @GetMapping("/index")
    public String index() {
        return "articles"; // Retourne au Dispatcher Servlet le fichier "articles.html"
    }
}
