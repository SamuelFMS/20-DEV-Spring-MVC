package fr.fms.SpringStockMvc.web;

import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.entities.Category;
import fr.fms.SpringStockMvc.services.ArticleService;
import fr.fms.SpringStockMvc.services.CartService;
import fr.fms.SpringStockMvc.services.CategoryService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Map;


@Controller @RequiredArgsConstructor
public class ArticleController {
    private final ArticleService articleService;
    private final CategoryService categoryService;
    private final CartService cartService;

    @GetMapping("/index")
    public String index(Model model,
                        @RequestParam(name="page", defaultValue = "0") int page,
                        @RequestParam(name="keyword", defaultValue = "")String keyword,
                        @RequestParam(name="categoryId", defaultValue = "") String categoryId,
                        HttpSession httpSession) {
        //List<Article> articles = articleService.getAllArticles();
        Page<Article> articles = articleService.searchArticlesByCategoryId(keyword, categoryId, page, 5);
        List<Category> categories = categoryService.getCategories();
        model.addAttribute("listArticle", articles);
        model.addAttribute("keyword", keyword);
        model.addAttribute("categories", categories);
        model.addAttribute("categoryId", categoryId);
        Map<Long, Integer> map = cartService.get(httpSession);
        model.addAttribute("cart", map);
        return "articles"; // Retourne au Dispatcher Servlet le fichier "articles.html"
    }

    @PostMapping("/delete")
    public String deleteArticle(@RequestParam("id") Long id,
                                @RequestParam(name="page", defaultValue = "0")int page,
                                @RequestParam(name="keyword", defaultValue ="") String keyword,
                                @RequestParam(name="categoryId", defaultValue = "") String categoryId,
                                RedirectAttributes redirectAttributes) {

        articleService.deleteArticle(id);

        redirectAttributes.addAttribute("page", page);
        redirectAttributes.addAttribute("keyword", keyword);
        redirectAttributes.addAttribute("categoryId", categoryId);
        return "redirect:/index";
    }

    @GetMapping("/article")
    public String article(Model model, @RequestParam(required = false) Long id) {
        Article article = id == null ? new Article() : articleService.getArticleById(id);
        model.addAttribute("article", article);
        return "article";
    }

    @PostMapping("/save")
    public String saveArticle(@ModelAttribute("article") @Valid Article article, BindingResult bindingResult) {
        if(bindingResult.hasErrors()){
            return "article";
        }
        articleService.saveArticle(article);
        return "redirect:/index";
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
