package edu.cibertec.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {


    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration auth) throws Exception {
        return auth.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain (HttpSecurity http) throws Exception {

        http.sessionManagement(sm->sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        http.csrf(csrf -> csrf.disable());
        http.authorizeHttpRequests((authz) -> {

                    authz.requestMatchers(HttpMethod.GET, "/api/usuarios/test/**").permitAll();
                    authz.requestMatchers(HttpMethod.GET, "/api/usuarios/**").hasAnyRole("ADMIN");
                    authz.requestMatchers(HttpMethod.POST, "/api/usuarios/**").hasAnyRole("ADMIN");
                    /* 
                    authz.requestMatchers(HttpMethod.PUT, "/api/usuarios/**").hasAuthority("ADMIN");
                    authz.requestMatchers(HttpMethod.DELETE, "/api/usuarios/**").hasAuthority("ADMIN");
                    */
                    authz.anyRequest().authenticated();
            }
            );
            
        http.httpBasic(Customizer.withDefaults());
        return http.build();
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}