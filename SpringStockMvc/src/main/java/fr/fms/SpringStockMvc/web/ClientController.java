package fr.fms.SpringStockMvc.web;

import fr.fms.SpringStockMvc.entities.Client;
import fr.fms.SpringStockMvc.services.ClientService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class ClientController {
    private final ClientService clientService;

    @GetMapping("/login")
    public String authentification(Model model, HttpSession session) {
        model.addAttribute("client", new Client());
        return "login";
    }

    @PostMapping("/login")
    public String trylogin(@ModelAttribute("client") @Valid Client client,
                           BindingResult bindingResult,
                           HttpSession httpSession) {
        if(bindingResult.hasErrors()){
            return "login";
        }
        if(!clientService.verifyLogin(client.getUser(), client.getHashedpassword(), httpSession)) {
            bindingResult.addError(new ObjectError("userDto", "Le mot de passe ou le login est incorrecte"));
            return "login";
        }
        return "redirect:/index";
    }

    @GetMapping("/register")
    public String register(Model model, HttpSession session) {
        model.addAttribute("client", new Client());
        return "register";
    }
    @PostMapping("/register")
    public String createAccount(@ModelAttribute("client") @Valid Client client, BindingResult bindingResult) {
        if(bindingResult.hasErrors()){
            return "register";
        }
        clientService.tryCreateUser(client.getUser(), client.getHashedpassword());
        return "redirect:/index";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        clientService.logout(session);
        return "redirect:/index";
    }
}
