package Global.shopping.com.onlineshop.service;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Global.shopping.com.onlineshop.model.User;
import Global.shopping.com.onlineshop.repository.UserRepository;

@Service
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private UserRepository repo;

    public User login(String username, String password) {
        Optional<User> userOptional = repo.findByUsername(username);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            if (user.getPassword().equals(password)) {
                logger.info("User {} logged in successfully", username);
                return user;
            }
        }
        return null;
    }

    public String register(String username, String email, String password, String confirmPassword) {
        if (username == null || username.isBlank() || email == null || email.isBlank()) {
            return "Username and email are required.";
        }
        if (!password.equals(confirmPassword)) {
            return "Passwords do not match.";
        }
        if (repo.findByUsername(username).isPresent()) {
            return "Username is already taken.";
        }

        User user = new User();
        String id = java.util.UUID.randomUUID().toString();
        user.setId(id);
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(password);

        logger.info("Registering user: {}", user);
        repo.save(user);
        return null;
    }

    public Optional<User> findByUsernameOrEmail(String usernameOrEmail) {
        Optional<User> byUsername = repo.findByUsername(usernameOrEmail);
        if (byUsername.isPresent()) {
            return byUsername;
        }
        return repo.findByEmail(usernameOrEmail);
    }

    public String resetPassword(User user, String password, String confirmPassword) {
        if (user == null) {
            return "User not found.";
        }
        if (password == null || password.isBlank()) {
            return "Password cannot be blank.";
        }
        if (!password.equals(confirmPassword)) {
            return "Passwords do not match.";
        }
        user.setPassword(password);
        repo.save(user);
        return null;
    }
}

