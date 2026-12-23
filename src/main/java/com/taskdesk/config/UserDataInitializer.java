package com.taskdesk.config;

import com.taskdesk.model.UserEntity;
import com.taskdesk.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class UserDataInitializer {

    @Bean
    public CommandLineRunner initializeUserDaya(UserRepository userRepository, PasswordEncoder passwordEncoder){
        return args -> {
            if(userRepository.findByUsername("taskdesk").isEmpty()){
                UserEntity user = new UserEntity();
                user.setUsername("taskdesk");
                user.setPassword(passwordEncoder.encode("Taskdesk@123"));
                user.setRole("USER");
                user.setEnabled(true);

                userRepository.save(user);
            }
            if(userRepository.findByUsername("admin").isEmpty()){
                UserEntity admin = new UserEntity();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin@123"));
                admin.setRole("ADMIN");
                admin.setEnabled(true);

                userRepository.save(admin);
            }
        };
    }
}
