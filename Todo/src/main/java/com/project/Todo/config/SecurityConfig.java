package com.project.Todo.config;

import com.project.Todo.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.net.http.HttpRequest;
import java.util.List;

@Configuration // spring assumes this part of code tells config
public class SecurityConfig
{
    @Bean
    public PasswordEncoder passwordEncoder() throws Exception
    {
        return new BCryptPasswordEncoder();//type of password encoder
    }
   //1.create Filter(before controller layer) for that filter we write config(conditions)
   //implicitly DI req http with sec constraints
    @Bean //Autowires functions required for HttpSec
    //needed when managed by session(Stateful),authentication by session timeout disabling it make it simple and scalable
    public SecurityFilterChain  filterChain(HttpSecurity http, JwtFilter jwtFilter) throws Exception
    {
        http.csrf(httpSecurityCsrfConfigurer -> httpSecurityCsrfConfigurer.disable());
        http.cors(cors->cors.configurationSource(corsConfigurationSource()));
        http.authorizeHttpRequests((auth)->auth.requestMatchers("/auth/**").permitAll().anyRequest().authenticated()).addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);


        return http.build();

    }

    public CorsConfigurationSource corsConfigurationSource()
    {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("*"));
        configuration.setAllowedMethods(List.of("GET","POST","PUT","DELETE"));
        configuration.setAllowedHeaders(List.of("*"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**",configuration);

         return source;
    }
}
