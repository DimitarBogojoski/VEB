package mk.ukim.finki.wp.lab.config;


import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder PasswordEncoder() {
    return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
        UserDetails admin= User.builder()
                .username("225104")
                .password("{noop}123")
                .roles("ADMIN")
                .build();
        return new InMemoryUserDetailsManager(admin);
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/","/dishes","/chefs","/css/**","/js/**","/images/**","/h2-console/**").permitAll().

                        requestMatchers("dishes/dish-form/**").hasRole("ADMIN").
                        requestMatchers("dishes/add").hasRole("ADMIN").
                        requestMatchers("dishes/edit/**").hasRole("ADMIN").
                        requestMatchers("dishes/delete/**").hasRole("ADMIN").

                        anyRequest().permitAll())
                        .formLogin(form -> form
                        .defaultSuccessUrl("/dishes",true).permitAll())
                        .logout(logout -> logout.logoutSuccessUrl("/dishes"));

        return http.build();
    }
}
