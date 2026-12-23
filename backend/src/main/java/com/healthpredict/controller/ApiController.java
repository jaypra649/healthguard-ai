package com.healthpredict.controller;
import com.healthpredict.dto.Requests.Profile;
import com.healthpredict.entity.*;
import com.healthpredict.repository.*;
import com.healthpredict.service.PredictionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.*;
@RestController @RequestMapping("/api")
public class ApiController {
  private final PredictionService service; private final PredictionRepository predictions; private final UserRepository users;
  public ApiController(PredictionService s, PredictionRepository p, UserRepository u) { service = s; predictions = p; users = u; }
  private static Long id(Principal p) { return Long.valueOf(p.getName()); }

  @GetMapping("/profile") public User profile(Principal me) { return users.findById(id(me)).orElseThrow(); }
  @PutMapping("/profile") public User update(Principal me, @Valid @RequestBody Profile r) {
    User u = profile(me);
    u.fullName = r.fullName(); u.age = r.age(); u.gender = r.gender();
    return users.save(u);
  }
  @PostMapping("/predict/{disease}")
  public Prediction predict(Principal me, @PathVariable String disease, @RequestBody Map<String, Double> in) throws Exception {
    return service.predict(id(me), disease, in);
  }
  // The user id comes from the token, so nobody can request another person's history.
  @GetMapping("/history") public List<Prediction> history(Principal me) { return predictions.findByUserIdOrderByIdDesc(id(me)); }
  @GetMapping("/admin/stats") public Map<String, Long> stats() {
    return Map.of("users", users.count(), "predictions", predictions.count(),
      "heart", predictions.countByDisease("heart"), "diabetes", predictions.countByDisease("diabetes"));
  }
}
