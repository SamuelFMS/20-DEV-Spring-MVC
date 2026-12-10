package fr.fms.SpringStockMvc.web;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class ClientController {
    @GetMapping("/login")
    public String authentification(Model model, HttpSession session) {
        return "login";
    }

    @GetMapping("/register")
    public String register(Model model, HttpSession session) {
        return "register";
    }
}
