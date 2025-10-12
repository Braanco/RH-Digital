package br.com.rh.projeto.confg;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class FilterChainConfig {
    //nao estar dando certo
    @Bean
    public SecurityFilterChain filterChain (HttpSecurity http) throws Exception {
        return http
                .csrf(cs -> cs.disable())
                .httpBasic(htp -> htp.disable())
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
                .build();

    }
}
