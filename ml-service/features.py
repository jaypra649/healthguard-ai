# name: (min, max), in model order
FEATURES = {
 "heart": dict(age=(18,100), sex=(0,1), cp=(1,4), trestbps=(70,250), chol=(100,600), fbs=(0,1),
   restecg=(0,2), thalach=(60,230), exang=(0,1), oldpeak=(0,7), slope=(1,3), ca=(0,3), thal=(3,7)),
 "diabetes": dict(Pregnancies=(0,20), Glucose=(0,300), BloodPressure=(0,200), SkinThickness=(0,100),
   Insulin=(0,900), BMI=(0,70), DiabetesPedigreeFunction=(0,3), Age=(18,100))}
