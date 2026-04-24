package com.example.datasec.config;

import com.example.datasec.model.User;
import com.example.datasec.model.UserRole;
import com.example.datasec.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initUsers(UserRepository userRepository) {
        return args -> {

            if (userRepository.findByUsername("Ayana").isEmpty()) {
                User user = new User();
                user.setFullName("Ayana Sarsen");
                user.setAddress("Almaty");
                user.setPhoneNumber("+77011234567");
                user.setEmail("ayana@mail.com");
                user.setUsername("Ayana");
                user.setPassword("ayana123");
                user.setRole(UserRole.USER);
                user.setBlocked(false);
                user.setFailedAttempts(0);

                userRepository.save(user);
            }

            if (userRepository.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setFullName("System Admin");
                admin.setAddress("DataSec Office");
                admin.setPhoneNumber("+77000000000");
                admin.setEmail("admin@datasec.com");
                admin.setUsername("admin");
                admin.setPassword("admin123");
                admin.setRole(UserRole.ADMIN);
                admin.setBlocked(false);
                admin.setFailedAttempts(0);

                userRepository.save(admin);
            }
        };
    }
}