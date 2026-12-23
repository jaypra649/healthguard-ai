package com.healthpredict.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name = "users")
public class User {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) public Long id;
  @Column(nullable = false, unique = true) public String email;
  @JsonIgnore @Column(nullable = false) public String passwordHash;
  @Column(nullable = false) public String fullName;
  @Column(nullable = false) public String role = "PATIENT";
  public Integer age;
  public String gender;
  public Instant createdAt = Instant.now();
}
