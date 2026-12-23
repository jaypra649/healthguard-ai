package com.healthpredict.config;
import com.healthpredict.entity.User;
import com.healthpredict.repository.UserRepository;
import com.healthpredict.service.TokenService;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.List;
@Configuration
public class SecurityConfig {
  @Bean BCryptPasswordEncoder encoder() { return new BCryptPasswordEncoder(11); }

  @Bean SecurityFilterChain chain(HttpSecurity http, TokenService tokens) throws Exception {
    var jwt = new OncePerRequestFilter() {
      @Override protected void doFilterInternal(HttpServletRequest q, HttpServletResponse s, FilterChain c)
          throws ServletException, IOException {
        String h = q.getHeader("Authorization");
        if (h != null && h.startsWith("Bearer ")) try {
          var claims = tokens.read(h.substring(7));
          SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(
            claims.getSubject(), null, List.of(new SimpleGrantedAuthority("ROLE_" + claims.get("role")))));
        } catch (RuntimeException e) { SecurityContextHolder.clearContext(); }
        c.doFilter(q, s);
      }
    };
    return http.csrf(c -> c.disable())
      .sessionManagement(m -> m.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
      .authorizeHttpRequests(a -> a.requestMatchers("/", "/index.html", "/error", "/api/auth/**").permitAll()
        .requestMatchers("/api/admin/**").hasRole("ADMIN").anyRequest().authenticated())
      .exceptionHandling(e -> e.authenticationEntryPoint((q, s, x) -> s.sendError(401)))
      .addFilterBefore(jwt, UsernamePasswordAuthenticationFilter.class).build();
  }

  @Bean CommandLineRunner admin(UserRepository users, BCryptPasswordEncoder enc,
      @Value("${app.admin-email}") String email, @Value("${app.admin-password}") String pw) {
    return args -> {
      if (email.isBlank() || pw.isBlank() || users.findByEmail(email.toLowerCase()).isPresent()) return;
      var u = new User();
      u.email = email.toLowerCase(); u.passwordHash = enc.encode(pw); u.fullName = "Administrator"; u.role = "ADMIN";
      users.save(u);
    };
  }
}
