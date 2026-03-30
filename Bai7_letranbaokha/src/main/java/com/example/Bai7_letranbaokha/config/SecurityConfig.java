package com.example.Bai7_letranbaokha.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        // 1. Tài nguyên tĩnh và trang công khai (Ai cũng vào được)
                        .requestMatchers("/", "/login", "/register", "/css/**", "/js/**",
                                "/images/**", "/webjars/**", "/uploads/**").permitAll()

                        // 2. Chỉ cho phép khách vãng lai XEM danh sách (GET /products hoặc /courses)
                        // Bỏ dấu ** đi để họ không vào được /products/add hay /products/edit
                        .requestMatchers(HttpMethod.GET, "/products", "/courses").permitAll()

                        // 3. Phân quyền ADMIN: Được phép Thêm, Sửa, Xóa và vào trang /admin
                        .requestMatchers("/products/add", "/products/edit/**", "/products/delete/**").hasAuthority("ADMIN")
                        .requestMatchers("/courses/add", "/courses/edit/**", "/courses/delete/**").hasAuthority("ADMIN")
                        .requestMatchers("/admin/**").hasAuthority("ADMIN")

                        // 4. Phân quyền USER: Các chức năng mua sắm, giỏ hàng, đặt hàng, đăng ký khóa học
                        // Chú ý: Admin cũng có thể mua hàng nên dùng hasAnyAuthority
                        .requestMatchers("/cart/**", "/order/**", "/enroll/**").hasAnyAuthority("USER", "STUDENT", "ADMIN")

                        // 5. Bất kỳ request nào khác đều yêu cầu đăng nhập
                        .anyRequest().authenticated()
                )
                .formLogin(login -> login
                        .loginPage("/login")               // Trang đăng nhập tùy chỉnh
                        .defaultSuccessUrl("/", true)      // Đăng nhập thành công về trang chủ
                        .failureUrl("/login?error=true")   // Lỗi đăng nhập
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/")             // Thoát xong về trang chủ
                        .deleteCookies("JSESSIONID")
                        .invalidateHttpSession(true)
                        .permitAll()
                );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}