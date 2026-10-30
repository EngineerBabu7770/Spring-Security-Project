package com.example.SpringSecurity;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import javax.sql.DataSource;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Autowired
    DataSource dataSource;

    @Autowired
    AuthTokenFilter authTokenFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http){
        http.csrf(AbstractHttpConfigurer::disable).
                authorizeHttpRequests(authorizeRequest ->
                authorizeRequest.
                        requestMatchers("/admin/**").hasRole("ADMIN").
                        requestMatchers("/user/**").hasAnyRole("USER","ADMIN").
                        requestMatchers("/login/**").permitAll().anyRequest().authenticated());
                http.addFilterBefore(authTokenFilter, UsernamePasswordAuthenticationFilter.class);
//        http.httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService(){
        UserDetails user1 = User.withUsername("user7").password(passwordEncoder().encode("password7")).roles("USER").build();
        UserDetails user2 = User.withUsername("user6").password("{noop}password2").roles("USER").build();
        UserDetails admin = User.withUsername("admin2").password(passwordEncoder().encode("password1")).roles("ADMIN").build();

//        return new InMemoryUserDetailsManager(user1,user2,admin);
         JdbcUserDetailsManager jdbcUserDetailsManager = new JdbcUserDetailsManager(dataSource);

         if(!jdbcUserDetailsManager.userExists(user1.getUsername())){
             jdbcUserDetailsManager.createUser(user1);
         }

        if(!jdbcUserDetailsManager.userExists(user2.getUsername())){
            jdbcUserDetailsManager.createUser(user2);
        }

        if(!jdbcUserDetailsManager.userExists(admin.getUsername())){
            jdbcUserDetailsManager.createUser(admin);
        }



        return jdbcUserDetailsManager;
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration builder){
        return builder.getAuthenticationManager();
    }
}
