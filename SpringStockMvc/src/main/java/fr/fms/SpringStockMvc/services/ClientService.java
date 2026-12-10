package fr.fms.SpringStockMvc.services;

import fr.fms.SpringStockMvc.dao.ClientRepository;
import fr.fms.SpringStockMvc.entities.Client;
import fr.fms.SpringStockMvc.entities.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClientService {
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    private final ClientRepository clientRepository;

    public String encodePassword(String password) {
        return encoder.encode(password);
    }

    public boolean verifyLogin(String username, String password) {
        Client clientToVerify = clientRepository.findByUser(username);
        if(clientToVerify == null) {
            return false;
        }
        return encoder.matches(clientToVerify.getHashedpassword(), password);
    }

    public Client tryCreateUser(String username, String password, Role role) {
        if(clientRepository.existsByUser(username)) {
            return null;
        }
        String hashedPassword = encodePassword(password);
        Client newClient= new Client(null, username, hashedPassword, role);
        clientRepository.save(newClient);
        return newClient;
    }
    public Client tryCreateUser(String username, String password) {
        return tryCreateUser(username, password, null);
    }

}
