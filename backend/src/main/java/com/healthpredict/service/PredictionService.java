package com.healthpredict.service;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.healthpredict.entity.Prediction;
import com.healthpredict.repository.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import java.util.*;
@Service
public class PredictionService {
  private record MlResult(int predictedClass, double probability, String modelUsed) {}
  private final RestClient ml;
  private final PredictionRepository predictions;
  private final UserRepository users;
  private final ObjectMapper json;
  public PredictionService(@Value("${app.ml-url}") String url, PredictionRepository p, UserRepository u, ObjectMapper j) {
    var f = new SimpleClientHttpRequestFactory();
    f.setConnectTimeout(3000); f.setReadTimeout(10000);
    ml = RestClient.builder().requestFactory(f).baseUrl(url).build();
    predictions = p; users = u; json = j;
  }
  public Prediction predict(Long userId, String disease, Map<String, Double> in) throws Exception {
    if (!disease.equals("heart") && !disease.equals("diabetes")) throw new IllegalArgumentException("Unknown disease");
    // Range validation happens in the ML service; its 400 response is passed back to the client.
    MlResult r = ml.post().uri("/predict/{d}", disease).header("Content-Type", "application/json")
                   .body(in).retrieve().body(MlResult.class);
    var p = new Prediction();
    p.user = users.getReferenceById(userId);
    p.disease = disease;
    p.predictedClass = r.predictedClass();
    p.probability = r.probability();
    p.modelUsed = r.modelUsed();
    p.riskCategory = r.probability() < .4 ? "Low" : r.probability() < .7 ? "Moderate" : "High";
    p.inputs = json.writeValueAsString(in);
    return predictions.save(p);
  }
}
