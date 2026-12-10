package fr.fms.SpringStockMvc.services;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CartService {
    public static final String PANIER_ATTRIBUTE_NAME = "panier";
    public void add(Long id, int quantity, HttpSession session) {
        Map<Long, Integer> monPanier = (Map<Long, Integer>)session.getAttribute(PANIER_ATTRIBUTE_NAME);
        if(monPanier == null) {
            monPanier = new HashMap<>();
        }
        int newquantity = quantity;
        if(monPanier.containsKey(id)) {
            newquantity += monPanier.get(id);
        }
        monPanier.put(id, newquantity);
        session.setAttribute(PANIER_ATTRIBUTE_NAME, monPanier);
    }

    public void set(Long id, int quantity, HttpSession session) {
        Map<Long, Integer> monPanier =  (Map<Long, Integer>)session.getAttribute(PANIER_ATTRIBUTE_NAME);
        if(monPanier == null) {
            monPanier = new HashMap<>();
        }
        if(quantity <= 0) {
            monPanier.remove(id);
        }
        else {
            monPanier.put(id, quantity);
        }
        session.setAttribute(PANIER_ATTRIBUTE_NAME, monPanier);
    }

    public Map<Long, Integer> get(HttpSession session){
        Map<Long, Integer> monPanier =  (Map<Long, Integer>)session.getAttribute(PANIER_ATTRIBUTE_NAME);
        if(monPanier == null) {
            monPanier = new HashMap<>();
        }
        session.setAttribute(PANIER_ATTRIBUTE_NAME, monPanier);
        return monPanier;
    }
}
