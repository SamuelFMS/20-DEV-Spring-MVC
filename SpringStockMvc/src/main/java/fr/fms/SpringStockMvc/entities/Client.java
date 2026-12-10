package fr.fms.SpringStockMvc.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Le nom d'utilisateur est obligatoire")
    @Size(min = 3, max = 100, message="Le nom d'utilisateur doit contenir entre 3 et 100 caractères")
    private String user;
    @NotBlank(message = "Le mot de passe est obligatoire")
    @Size(min = 3, max = 100, message="Le mot de passe doit contenir entre 3 et 100 caractères")
    private String hashedpassword;
    @ManyToOne
    private Role role;
}
