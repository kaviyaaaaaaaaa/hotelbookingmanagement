package com.cozyhavenstay.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Autowired
    private MyUserDetailsService myUserDetailsService;

    // Password encoder bean
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // DAO auth provider using MyUserDetailsService
    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(myUserDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    // expose AuthenticationManager
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    // security filter chain with method+path-based rules according to your requirements
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .authenticationProvider(authenticationProvider())
            .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth

                /* ---------- Public endpoints ---------- */
                .requestMatchers(HttpMethod.POST, "/users/register").permitAll()
                .requestMatchers(HttpMethod.POST, "/auth/login").permitAll()

                // browsing/searching (public)
                .requestMatchers(HttpMethod.GET, "/hotels/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/rooms/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/reviews/hotel/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/rooms/available").permitAll()

                /* ---------- USER (guest) permissions ---------- */
                .requestMatchers(HttpMethod.POST, "/bookings").hasRole("USER")
                .requestMatchers(HttpMethod.PUT, "/bookings/*/cancel").hasRole("USER")
                .requestMatchers(HttpMethod.GET, "/bookings/user/*").hasRole("USER")

                // Payments and refunds by user
                .requestMatchers(HttpMethod.POST, "/payments").hasRole("USER")
                .requestMatchers(HttpMethod.POST, "/refunds").hasRole("USER")

                // Reviews
                .requestMatchers(HttpMethod.POST, "/reviews").hasRole("USER")
                .requestMatchers(HttpMethod.GET, "/reviews/user/*").hasRole("USER")

                // Booking details (user can see own, owner/admin can see theirs)
                .requestMatchers(HttpMethod.GET, "/bookings/*").hasAnyRole("USER", "HOTEL_OWNER", "ADMIN")

                /* ---------- HOTEL_OWNER permissions ---------- */
                .requestMatchers(HttpMethod.POST, "/rooms").hasRole("HOTEL_OWNER")
                .requestMatchers(HttpMethod.PUT, "/rooms/*").hasRole("HOTEL_OWNER")
                .requestMatchers(HttpMethod.DELETE, "/rooms/*").hasRole("HOTEL_OWNER")

                .requestMatchers(HttpMethod.POST, "/hotels").hasAnyRole("HOTEL_OWNER", "ADMIN")
                .requestMatchers(HttpMethod.PUT, "/hotels/*").hasAnyRole("HOTEL_OWNER", "ADMIN")

                // View bookings for their hotel
                .requestMatchers(HttpMethod.GET, "/bookings/hotel/*").hasAnyRole("HOTEL_OWNER", "ADMIN")

                // Refund processing
                .requestMatchers(HttpMethod.PUT, "/refunds/*/status").hasAnyRole("HOTEL_OWNER", "ADMIN")
                .requestMatchers(HttpMethod.GET, "/refunds/*").hasAnyRole("HOTEL_OWNER", "ADMIN")

                // Update payment/refund status
                .requestMatchers(HttpMethod.PUT, "/payments/*/status/*").hasAnyRole("HOTEL_OWNER", "ADMIN")

                /* ---------- ADMIN permissions ---------- */
                .requestMatchers(HttpMethod.DELETE, "/users/*").hasRole("ADMIN")
                .requestMatchers(HttpMethod.GET, "/users").hasRole("ADMIN")

                .requestMatchers(HttpMethod.DELETE, "/hotels/*").hasRole("ADMIN")

                .requestMatchers(HttpMethod.GET, "/bookings/**").hasRole("ADMIN")

                /* ---------- Fallback ---------- */
                .anyRequest().authenticated()
            )
            .httpBasic();

        return http.build();
    }
}
