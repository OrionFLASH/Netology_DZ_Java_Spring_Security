package ru.netology.secureapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Конфигурация безопасности приложения.
 * Настраивает правила доступа к endpoint и стандартную форму входа.
 */
@Configuration
public class SecurityConfig {

    /**
     * Правила авторизации:
     * /public доступен всем, остальные endpoint требуют входа.
     *
     * @param http объект конфигурации HTTP-безопасности.
     * @return готовая цепочка фильтров безопасности.
     * @throws Exception ошибка при сборке конфигурации.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(final HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/public").permitAll()
                .anyRequest().authenticated()
            )
            .formLogin(form -> form.defaultSuccessUrl("/private", true))
            .logout(logout -> logout.logoutSuccessUrl("/public"));

        return http.build();
    }

    /**
     * Настройка пользователя в памяти для учебного примера.
     * Логин и пароль можно переопределить через переменные окружения.
     *
     * @return сервис загрузки данных пользователя.
     */
    @Bean
    public UserDetailsService userDetailsService() {
        final String username = System.getenv().getOrDefault("APP_SECURITY_USER", "netology");
        final String passwordRaw = System.getenv().getOrDefault("APP_SECURITY_PASSWORD", "netology_pass");

        final PasswordEncoder encoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
        final UserDetails user = User.withUsername(username)
            .password(encoder.encode(passwordRaw))
            .roles("USER")
            .build();

        return new InMemoryUserDetailsManager(user);
    }
}
