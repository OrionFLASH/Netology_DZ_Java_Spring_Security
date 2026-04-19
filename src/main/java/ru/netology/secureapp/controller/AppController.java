package ru.netology.secureapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Контроллер с публичным и защищённым endpoint.
 */
@RestController
public class AppController {

    /**
     * Публичная страница.
     *
     * @return приветственное сообщение, доступное без авторизации.
     */
    @GetMapping("/public")
    public String publicEndpoint() {
        return "Публичный endpoint: доступ без авторизации.";
    }

    /**
     * Защищённая страница.
     *
     * @return сообщение, доступное только после входа.
     */
    @GetMapping("/private")
    public String privateEndpoint() {
        return "Закрытый endpoint: вы авторизованы.";
    }
}
