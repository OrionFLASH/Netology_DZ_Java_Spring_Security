package ru.netology.secureapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Точка входа в учебное Spring Boot приложение.
 * Класс поднимает контекст и запускает встроенный веб-сервер.
 */
@SpringBootApplication
public class SecureAppApplication {

    /**
     * Главный метод запуска приложения.
     *
     * @param args аргументы командной строки.
     */
    public static void main(final String[] args) {
        SpringApplication.run(SecureAppApplication.class, args);
    }
}
