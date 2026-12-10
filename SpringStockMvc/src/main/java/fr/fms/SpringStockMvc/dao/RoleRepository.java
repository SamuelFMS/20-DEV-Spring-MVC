package fr.fms.SpringStockMvc.dao;

import fr.fms.SpringStockMvc.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
}
