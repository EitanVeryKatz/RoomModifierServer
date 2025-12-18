package com.roomai;

import com.roomai.db.user.User;
import com.roomai.db.user.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import jakarta.transaction.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    @Transactional
    @Rollback(false)
    void testCreateNewUser() {
        // שלב א': הכנה
        User newUser = new User();
        newUser.setUsername("Spock");
        newUser.setEmail("science@enterprise.com");

        User savedUser = userRepository.save(newUser);

        assertThat(savedUser.getId()).isNotNull();
        assertThat(savedUser.getUsername()).isEqualTo("Spock");

        System.out.println("Test finished! Created user ID: " + savedUser.getId());
    }
}