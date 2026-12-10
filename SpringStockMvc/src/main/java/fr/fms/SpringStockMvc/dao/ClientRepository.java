package fr.fms.SpringStockMvc.dao;

import fr.fms.SpringStockMvc.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository  extends JpaRepository<Client, Long> {
    Client findByUser(String user);
    boolean existsByUser(String user);
}
