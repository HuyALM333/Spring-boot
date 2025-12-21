package com.example.My_projectDEMO.config;

import com.example.My_projectDEMO.service.UserService;
import com.example.My_projectDEMO.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.List;
import java.util.Optional;

@Configuration
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthSuccessHandler authSuccessHandler;

    @Bean
    public AuthenticationProvider customAuthenticationProvider() {
        return new AuthenticationProvider() {
            @Override
            public Authentication authenticate(Authentication authentication) throws AuthenticationException {
                String email = authentication.getName();
                String password = authentication.getCredentials().toString();

                System.out.println(" DEBUG: Attempting login for email: " + email);

                Optional<User> userOpt = userService.findByEmail(email);
                if (userOpt.isEmpty()) {
                    System.out.println(" DEBUG: User not found: " + email);
                    throw new BadCredentialsException("User not found");
                }

                User user = userOpt.get();
                System.out.println(" DEBUG: User found: " + user.getEmail() + ", Role: " + user.getRole());

                // Kiểm tra password
                if (!passwordEncoder.matches(password, user.getPassword())) {
                    System.out.println(" DEBUG: Password mismatch for user: " + email);
                    throw new BadCredentialsException("Invalid password");
                }

                System.out.println(" DEBUG: Password correct for user: " + email + ", Role: " + user.getRole());

                // Tạo authorities
                List<SimpleGrantedAuthority> authorities = List.of(new SimpleGrantedAuthority(user.getRole().name()));

                return new UsernamePasswordAuthenticationToken(email, null, authorities);
            }

            @Override
            public boolean supports(Class<?> authentication) {
                return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
            }
        };
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .authenticationProvider(customAuthenticationProvider()) // ✅ Sử dụng custom auth provider
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        // Public access
                        .requestMatchers("/", "/home", "/about", "/contact", "/contact/form", "/products",
                                "/products/productdetail/**")
                        .permitAll()
                        .requestMatchers("/login", "/register").permitAll()
                        .requestMatchers("/forgot-password", "/verify-code", "/reset-password").permitAll() //
                        .requestMatchers("/admin/login").permitAll() // ư
                        .requestMatchers("/css/**", "/js/**", "/images/**", "/static/**", "/webjars/**").permitAll()

                        // Default redirect after login - cần authentication
                        .requestMatchers("/default").authenticated()

                        // ===== USER MANAGEMENT - Phân quyền chặt chẽ =====
                        .requestMatchers("/admin/users/**").hasAnyAuthority("ADMIN", "SUPERADMIN")

                        // Admin panel - General access
                        .requestMatchers("/admin/**").hasAnyAuthority("ADMIN", "SUPERADMIN")

                        // SuperAdmin exclusive
                        .requestMatchers("/superadmin/**").hasAuthority("SUPERADMIN")

                        // User profile access
                        .requestMatchers("/profile/**").hasAnyAuthority("USER", "ADMIN", "SUPERADMIN")

                        // Reviews - User must be logged in to submit
                        .requestMatchers("/reviews/submit", "/reviews/*/helpful").authenticated()

                        // WebSocket chat
                        .requestMatchers("/ws/**", "/app/**", "/topic/**").permitAll()

                        .anyRequest().authenticated())
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        .successHandler(authSuccessHandler) // Sử dụng custom success handler
                        .failureUrl("/login?error=true")
                        .permitAll())
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/?logout=true")
                        .invalidateHttpSession(true) // Xóa session
                        .deleteCookies("JSESSIONID") // Xóa cookies
                        .clearAuthentication(true)
                        .addLogoutHandler((request, response, auth) -> {
                            // Clear user session attributes khi logout
                            if (request.getSession(false) != null) {
                                request.getSession().removeAttribute("userId");
                                request.getSession().removeAttribute("userEmail");
                                request.getSession().removeAttribute("userRole");
                            }
                        })
                        .permitAll())
                .sessionManagement(session -> session
                        .maximumSessions(1) // Giới hạn 1 session per user
                        .maxSessionsPreventsLogin(false) // Cho phép login mới kick session cũ
                );

        return http.build();
    }

    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowCredentials(true);
        config.setAllowedOriginPatterns(List.of("*"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return new CorsFilter(source);
    }
}
