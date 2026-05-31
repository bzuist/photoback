package com.example.app.init;

import com.example.app.entity.Message;
import com.example.app.entity.PhotographerProfile;
import com.example.app.entity.Role;
import com.example.app.entity.User;
import com.example.app.repository.MessageRepository;
import com.example.app.repository.PhotographerRepository;
import com.example.app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Заполняет БД тестовыми данными при первом запуске.
 * Запускается только если таблица users пуста.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PhotographerRepository photographerRepository;
    private final MessageRepository messageRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) {
            log.info("Database already seeded, skipping.");
            return;
        }

        log.info("Seeding database with test data...");

        // --- Пользователи ---
        User alice = createUser("alice@example.com", "password123", "Алиса Иванова", Role.ROLE_USER);
        User bob   = createUser("bob@example.com",   "password123", "Боб Петров",   Role.ROLE_USER);
        User admin = createUser("admin@example.com", "admin123",    "Администратор", Role.ROLE_ADMIN);

        // --- Фотографы ---
        User photo1 = createUser("ivan@photo.com",  "password123", "Иван Краснов",   Role.ROLE_PHOTOGRAPHER);
        User photo2 = createUser("maria@photo.com", "password123", "Мария Светлова", Role.ROLE_PHOTOGRAPHER);
        User photo3 = createUser("alex@photo.com",  "password123", "Алексей Горин",  Role.ROLE_PHOTOGRAPHER);
        User photo4 = createUser("olga@photo.com",  "password123", "Ольга Зайцева",  Role.ROLE_PHOTOGRAPHER);
        User photo5 = createUser("nikita@photo.com","password123", "Никита Лебедев", Role.ROLE_PHOTOGRAPHER);

        // --- Профили фотографов ---
        createProfile(photo1, "Москва",
                "Профессиональный фотограф с 8-летним опытом. Специализируюсь на свадебной и портретной съёмке.",
                8500.0,
                List.of("Свадебная съёмка", "Портрет", "Love Story"),
                List.of(
                        "https://images.unsplash.com/photo-1519741497674-611481863552?w=800",
                        "https://images.unsplash.com/photo-1606216794074-735e91aa2c92?w=800",
                        "https://images.unsplash.com/photo-1511285560929-80b456fea0bc?w=800",
                        "https://images.unsplash.com/photo-1583939003579-730e3918a45a?w=800"
                )
        );

        createProfile(photo2, "Санкт-Петербург",
                "Художественный фотограф, влюблённый в естественный свет. Снимаю людей такими, какие они есть.",
                6000.0,
                List.of("Портрет", "Семейная съёмка", "Дети"),
                List.of(
                        "https://images.unsplash.com/photo-1531746020798-e6953c6e8e04?w=800",
                        "https://images.unsplash.com/photo-1524250502761-1ac6f2e30d43?w=800",
                        "https://images.unsplash.com/photo-1506794778202-cad84cf45f1d?w=800"
                )
        );

        createProfile(photo3, "Москва",
                "Коммерческий и репортажный фотограф. Работаю с брендами, организую предметную съёмку.",
                12000.0,
                List.of("Коммерческая съёмка", "Репортаж", "Предметная съёмка"),
                List.of(
                        "https://images.unsplash.com/photo-1542038784456-1ea8e935640e?w=800",
                        "https://images.unsplash.com/photo-1452587925148-ce544e77e70d?w=800",
                        "https://images.unsplash.com/photo-1471341971476-ae15ff5dd4ea?w=800"
                )
        );

        createProfile(photo4, "Екатеринбург",
                "Свадебный и семейный фотограф. Люблю живые эмоции и искренние моменты.",
                5500.0,
                List.of("Свадебная съёмка", "Семейная съёмка", "Love Story"),
                List.of(
                        "https://images.unsplash.com/photo-1519225421980-715cb0215aed?w=800",
                        "https://images.unsplash.com/photo-1529636798458-92182e662485?w=800",
                        "https://images.unsplash.com/photo-1537633552985-df8429e8048b?w=800"
                )
        );

        createProfile(photo5, "Новосибирск",
                "Пейзажный и стрит-фотограф. Провожу авторские мастер-классы и фотовыезды.",
                4000.0,
                List.of("Пейзаж", "Стрит", "Мастер-класс"),
                List.of(
                        "https://images.unsplash.com/photo-1500534314209-a25ddb2bd429?w=800",
                        "https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=800",
                        "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?w=800"
                )
        );

        // --- Тестовые сообщения ---
        createMessage(alice, photo1, "Добрый день! Хочу заказать свадебную съёмку. Когда вы свободны?");
        createMessage(photo1, alice, "Здравствуйте! Я свободен в следующие выходные. Расскажите подробнее о вашем событии.");
        createMessage(alice, photo1, "Свадьба 15 июня, примерно 8 часов съёмки. Какова стоимость?");
        createMessage(photo1, alice, "За полный день (8 часов) — 25 000 ₽. Включает обработку 300+ фото и фотокнигу.");

        createMessage(bob, photo2, "Привет! Хочу сделать семейные фотографии на природе.");
        createMessage(photo2, bob, "Отлично! Обожаю съёмки на природе. Где вы находитесь?");

        log.info("Database seeded successfully: {} users, {} photographers, {} messages.",
                userRepository.count(), photographerRepository.count(), messageRepository.count());
    }

    private User createUser(String email, String password, String name, Role role) {
        return userRepository.save(User.builder()
                .email(email)
                .password(passwordEncoder.encode(password))
                .name(name)
                .role(role)
                .build());
    }

    private void createProfile(User user, String city, String description, Double price,
                                List<String> services, List<String> portfolioImages) {
        photographerRepository.save(PhotographerProfile.builder()
                .user(user)
                .city(city)
                .description(description)
                .price(price)
                .services(services)
                .portfolioImages(portfolioImages)
                .build());
    }

    private void createMessage(User sender, User receiver, String content) {
        messageRepository.save(Message.builder()
                .sender(sender)
                .receiver(receiver)
                .content(content)
                .createdAt(LocalDateTime.now())
                .build());
    }
}
