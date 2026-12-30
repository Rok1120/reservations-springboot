package be.iccbxl.pid.reservations_springboot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder.BCryptVersion;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity(prePostEnabled = true)
public class SpringSecurityConfig {
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(BCryptVersion.$2Y, 12);
    }

    @Bean
    public SecurityFilterChain configure(HttpSecurity http) throws Exception {
        return http
                .cors(Customizer.withDefaults())
                //.csrf(Customizer.withDefaults())
                .csrf(csrf -> csrf.disable()) // Désactiver temporairement la protection CSRF
                .authorizeHttpRequests(auth -> { auth
                        .requestMatchers("/").permitAll()
                        .requestMatchers("/login", "/login**", "/css/**", "/js/**",
                                "/forgot-password", "/reset-password", "/reset-success",
                                "/registration", "/register").permitAll()
                        .requestMatchers("/admin").hasRole("ADMIN")
                        .requestMatchers("/user").hasRole("MEMBER")

                        // API
                        .requestMatchers("/api/public/**").permitAll()
                        .requestMatchers("/api/artists", "/api/artists/**").permitAll()
                        .requestMatchers("/api/admin/**").hasRole("ADMIN")
                        .anyRequest().authenticated();
                })
                .httpBasic(Customizer.withDefaults()) // Authentification HTTP Basic (utile pour les tests)
                .formLogin((form) -> form
                        .loginPage("/login")
                        .usernameParameter("login")
                        .failureUrl("/login?loginError=true")
                        .permitAll())
                .logout((logout) -> logout.permitAll())
                .build();
    }
}