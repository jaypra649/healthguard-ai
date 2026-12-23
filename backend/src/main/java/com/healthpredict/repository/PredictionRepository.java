package com.healthpredict.repository;
import com.healthpredict.entity.Prediction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PredictionRepository extends JpaRepository<Prediction, Long> {
  List<Prediction> findByUserIdOrderByIdDesc(Long userId);
  long countByDisease(String disease);
}
