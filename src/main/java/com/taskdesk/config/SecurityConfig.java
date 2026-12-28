    package com.taskdesk.config;


    import com.taskdesk.security.JwtAuthenticationFilter;
    import org.springframework.context.annotation.Bean;
    import org.springframework.context.annotation.Configuration;
    import org.springframework.http.HttpMethod;
//    import org.springframework.security.config.Customizer;
    import org.springframework.http.HttpStatus;
    import org.springframework.security.authentication.AuthenticationManager;
    import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
    import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
    import org.springframework.security.config.annotation.web.builders.HttpSecurity;
    import org.springframework.security.config.http.SessionCreationPolicy;
    import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
    import org.springframework.security.crypto.password.PasswordEncoder;
    import org.springframework.security.web.SecurityFilterChain;
    import org.springframework.security.web.authentication.HttpStatusEntryPoint;
    import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

    @Configuration
    @EnableMethodSecurity
    public class SecurityConfig {

        @Bean
        public PasswordEncoder passwordEncoder(){
            return new BCryptPasswordEncoder(10);
        }

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtAuthenticationFilter jwtAuthenticationFilter)throws Exception{
            http
                    .csrf(csrf->csrf.disable())
                    .authorizeHttpRequests(auth->
                            auth.requestMatchers("/api/auth/login","/api/auth/refresh").permitAll()
                                    .requestMatchers(
                                            "/swagger-ui/**",
                                            "/v3/api-docs/**"
                                    ).permitAll()
                                    .requestMatchers("/api/Admin/**").hasRole("ADMIN")
                                    .requestMatchers(HttpMethod.DELETE,"/api/tasks/**").hasAuthority("TASK_DELETE")
                                    .anyRequest().authenticated())
                    .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                    .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                    .httpBasic(httpBasic ->httpBasic.disable())
                    .exceptionHandling(exception ->
                            exception.authenticationEntryPoint(
                                    new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)
                            )
                    );

            return http.build();
        }

        @Bean
        public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception{
            return configuration.getAuthenticationManager();
        }
    }
