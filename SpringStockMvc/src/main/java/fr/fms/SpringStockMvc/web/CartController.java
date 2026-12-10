package fr.fms.SpringStockMvc.web;

import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.services.ArticleService;
import fr.fms.SpringStockMvc.services.CartService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;
    private final ArticleService articleService;

    @GetMapping("/cart")
    public String panier(Model model, HttpSession session) {
        Map<Long, Integer> monPanier = cartService.get(session);
        List<Long> mesIdsArticles = monPanier.keySet().stream().toList();
        List<Article> articlePanier = articleService.findByIds(mesIdsArticles);
        LinkedHashMap<Article, Integer> monPanierArticle = new LinkedHashMap<>(); // conserve l'ordre d'insertion
        for (Article article : articlePanier) {
            monPanierArticle.put(article, monPanier.get(article.getId()));
        }

        model.addAttribute("cart", monPanierArticle);
        double total = 0;
        for (Map.Entry<Article, Integer> article : monPanierArticle.entrySet()) {
            total += article.getValue() * article.getKey().getPrice();
        }
        model.addAttribute("total", total);
        return "panier";
    }

    @PostMapping("/cart-add")
    public String addToCart(@RequestParam Long idArticle,
                            @RequestParam(name="page", defaultValue = "0")int page,
                            @RequestParam(name="keyword", defaultValue ="") String keyword,
                            @RequestParam(name="categoryId", defaultValue = "") String categoryId,
                            HttpSession httpSession,
                            RedirectAttributes redirectAttributes) {
        cartService.add(idArticle,1, httpSession);
        redirectAttributes.addAttribute("page", page);
        redirectAttributes.addAttribute("keyword", keyword);
        redirectAttributes.addAttribute("categoryId", categoryId);
        return "redirect:/index";
    }

    @PostMapping("/cart-update")
    public String updateCart(Model model,
                             @RequestParam Long idArticle,
                             @RequestParam int quantity,
                             @RequestParam(name="page", defaultValue = "0")int page,
                             @RequestParam(name="keyword", defaultValue ="") String keyword,
                             @RequestParam(name="categoryId", defaultValue = "") String categoryId,
                             HttpSession httpSession,
                             RedirectAttributes redirectAttributes){
        cartService.set(idArticle,quantity, httpSession);
        redirectAttributes.addAttribute("page", page);
        redirectAttributes.addAttribute("keyword", keyword);
        redirectAttributes.addAttribute("categoryId", categoryId);
        return "redirect:/index";
    }
}
