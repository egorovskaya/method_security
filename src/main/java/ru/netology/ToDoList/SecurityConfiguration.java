package ru.netology.ToDoList;

import com.fasterxml.jackson.annotation.JsonTypeName;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

@EnableGlobalMethodSecurity(securedEnabled = true, prePostEnabled = true, jsr250Enabled = true)
public class SecurityConfiguration extends WebSecurityConfigurerAdapter {
    @Bean
    public PasswordEncoder encoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.formLogin()
                .and()
                .authorizeRequests().antMatchers("/hello").permitAll()
                .and()
                .authorizeRequests().anyRequest().authenticated();
    }


    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.inMemoryAuthentication()
                .withUser("Grigirii")
                .password(encoder().encode("password"))
                .roles("read", "write")
                .and()
                .withUser("Ivan")
                .password(encoder().encode("qwerty"))
                .roles("read")
                .and()
                .withUser("Vladimir")
                .password(encoder().encode("asdfg"))
                .roles("READ", "DELETE")
                .and()
                .withUser("Vasilii")
                .password(encoder().encode("12345"))
                .authorities("WRITE");
    }
}

