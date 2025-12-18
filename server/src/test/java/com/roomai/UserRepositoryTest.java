package com.roomai;

import com.roomai.user.User;
import com.roomai.user.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import jakarta.transaction.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest // 1. אומר לספרינג: "תטען את כל המערכת כאילו האפליקציה עלתה באמת"
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository; // מזריקים את הריפוזיטורי (כמו שעשינו קודם)

    @Test // 2. זה הסימן לאינטליג'יי שזה טסט שאפשר להריץ
    @Transactional // שומר על הסדר בטרנזקציות
    @Rollback(false) // 🛑 שים לב: זה משאיר את המידע ב-DB כדי שתוכל לראות אותו ב-pgAdmin
    void testCreateNewUser() {
        // שלב א': הכנה
        User newUser = new User();
        newUser.setUsername("Spock");
        newUser.setEmail("science@enterprise.com");

        // שלב ב': ביצוע הפעולה
        User savedUser = userRepository.save(newUser);

        // שלב ג': בדיקה שהכל עבד (Assertions)
        // אנחנו שואלים: האם למשתמש שנשמר יש ID? (כי ה-DB אמור לתת לו מספר)
        assertThat(savedUser.getId()).isNotNull();
        assertThat(savedUser.getUsername()).isEqualTo("Spock");

        System.out.println("Test finished! Created user ID: " + savedUser.getId());
    }
}