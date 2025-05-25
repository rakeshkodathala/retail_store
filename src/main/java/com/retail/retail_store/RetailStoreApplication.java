package com.retail.retail_store;

import com.retail.retail_store.model.User;
import com.retail.retail_store.repository.CategoryRepository;
import com.retail.retail_store.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class RetailStoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(RetailStoreApplication.class, args);
    }

    @Bean
    public CommandLineRunner createTestUser(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                User user = new User(null, "admin", passwordEncoder.encode("admin123"), "ROLE_ADMIN");
                userRepository.save(user);
            }
        };
    }

}
