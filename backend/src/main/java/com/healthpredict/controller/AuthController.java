package com.healthpredict.controller;
import com.healthpredict.dto.Requests.*;
import com.healthpredict.entity.User;
import com.healthpredict.repository.UserRepository;
import com.healthpredict.service.TokenService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.Map;
@RestController @RequestMapping("/api/auth")
public class AuthController {
  private final UserRepository users; private final BCryptPasswordEncoder enc; private final TokenService tokens;
  public AuthController(UserRepository u, BCryptPasswordEncoder e, TokenService t) { users = u; enc = e; tokens = t; }

  @PostMapping("/register") public Map<String, String> register(@Valid @RequestBody Register r) {
    String email = r.email().trim().toLowerCase();
    if (users.findByEmail(email).isPresent()) throw new ResponseStatusException(HttpStatus.CONFLICT);
    var u = new User();
    u.email = email; u.fullName = r.fullName(); u.passwordHash = enc.encode(r.password());
    return Map.of("token", tokens.create(users.save(u)), "role", u.role);
  }
  @PostMapping("/login") public Map<String, String> login(@Valid @RequestBody Login r) {
    var u = users.findByEmail(r.email().trim().toLowerCase())
      .filter(x -> enc.matches(r.password(), x.passwordHash))
      .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));
    return Map.of("token", tokens.create(u), "role", u.role);
  }
}
