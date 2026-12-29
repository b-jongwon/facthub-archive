package com.example.facthub;

import com.example.facthub.model.Types;
import com.example.facthub.model.User;
import com.example.facthub.store.InMemoryStore;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.time.LocalDateTime;

@SpringBootApplication
public class FacthubApplication {
    public static void main(String[] args) { SpringApplication.run(FacthubApplication.class, args); }

    @Bean
    CommandLineRunner initAdmin(InMemoryStore store) {
        return args -> {
            if (store.users.isEmpty()) {
                long id = store.nextUserId();
                store.users.put(id, new User(id, "moderator@example.invalid", java.util.UUID.randomUUID().toString(), "moderator", Types.UserRole.ADMIN, Types.UserStatus.ACTIVE, LocalDateTime.now()));
            }
        };
    }
}
