import json, joblib, numpy as np, pandas as pd
from sklearn.compose import ColumnTransformer
from sklearn.impute import SimpleImputer
from sklearn.preprocessing import StandardScaler, OneHotEncoder
from sklearn.pipeline import Pipeline, make_pipeline
from sklearn.model_selection import train_test_split, GridSearchCV, StratifiedKFold, cross_val_score
from sklearn.linear_model import LogisticRegression
from sklearn.tree import DecisionTreeClassifier
from sklearn.ensemble import RandomForestClassifier
from sklearn.svm import SVC
from sklearn import metrics as m
from features import FEATURES

URL = {"heart": "https://archive.ics.uci.edu/ml/machine-learning-databases/heart-disease/processed.cleveland.data",
       "diabetes": "https://raw.githubusercontent.com/jbrownlee/Datasets/master/pima-indians-diabetes.data.csv"}
MODELS = {
 "LogisticRegression": (LogisticRegression(max_iter=2000, class_weight="balanced"), {"model__C": [.01,.1,1,10]}),
 "DecisionTree": (DecisionTreeClassifier(class_weight="balanced", random_state=42), {"model__max_depth": [3,5,7]}),
 "RandomForest": (RandomForestClassifier(class_weight="balanced", random_state=42),
                  {"model__n_estimators": [150,300], "model__max_depth": [5,8,None]}),
 "SVM": (SVC(probability=True, class_weight="balanced", random_state=42),
         {"model__C": [.1,1,10], "model__gamma": [.01,.1]})}

report = {}
for disease, spec in FEATURES.items():
    cols = list(spec)
    df = pd.read_csv(URL[disease], header=None, names=cols + ["target"], na_values="?")
    X, y = df[cols].copy(), (df["target"] > 0).astype(int)
    if disease == "diabetes":
        zero = ["Glucose","BloodPressure","SkinThickness","Insulin","BMI"]
        X[zero] = X[zero].replace(0, np.nan)
    cat = ["cp","restecg","slope","thal"] if disease == "heart" else []
    num = [c for c in cols if c not in cat]
    prep = ColumnTransformer([
        ("num", make_pipeline(SimpleImputer(strategy="median"), StandardScaler()), num),
        ("cat", make_pipeline(SimpleImputer(strategy="most_frequent"), OneHotEncoder(handle_unknown="ignore")), cat)])
    Xa, Xt, ya, yt = train_test_split(X, y, test_size=.2, stratify=y, random_state=42)
    results, searches = {}, {}
    for name, (model, grid) in MODELS.items():
        s = GridSearchCV(Pipeline([("prep", prep), ("model", model)]), grid, scoring="roc_auc",
                         cv=StratifiedKFold(5, shuffle=True, random_state=42)).fit(Xa, ya)
        p, pr = s.predict(Xt), s.predict_proba(Xt)[:, 1]
        searches[name] = s
        results[name] = dict(cv_auc=s.best_score_, accuracy=m.accuracy_score(yt,p),
            precision=m.precision_score(yt,p), recall=m.recall_score(yt,p), f1=m.f1_score(yt,p),
            roc_auc=m.roc_auc_score(yt,pr), confusion_matrix=m.confusion_matrix(yt,p).tolist())
    best = max(searches, key=lambda n: searches[n].best_score_)  # chosen without the test set
    cv10 = cross_val_score(searches[best].best_estimator_, Xa, ya, scoring="roc_auc",
                           cv=StratifiedKFold(10, shuffle=True, random_state=42))
    joblib.dump({"model": searches[best].best_estimator_, "name": best}, f"{disease}.pkl")
    report[disease] = dict(best=best, cv10_auc_mean=cv10.mean(), cv10_auc_std=cv10.std(), models=results)
with open("metrics.json","w") as f: json.dump(report, f, indent=2)
print(json.dumps(report, indent=2))
