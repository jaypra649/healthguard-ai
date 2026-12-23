package com.healthpredict.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.Instant;
@Entity @Table(name = "predictions")
public class Prediction {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) public Long id;
  @JsonIgnore @ManyToOne(optional = false, fetch = FetchType.LAZY) public User user;
  public String disease, riskCategory, modelUsed;
  public int predictedClass;
  public double probability;
  @Column(columnDefinition = "TEXT") public String inputs;
  public Instant createdAt = Instant.now();
}
