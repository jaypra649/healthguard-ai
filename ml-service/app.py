import math, joblib, numpy as np, pandas as pd
from flask import Flask, request, jsonify
from features import FEATURES

app = Flask(__name__)
MODELS = {d: joblib.load(f"{d}.pkl") for d in FEATURES}

@app.post("/predict/<disease>")
def predict(disease):
    if disease not in FEATURES: return jsonify(error="Unknown disease"), 404
    body, row = request.get_json(silent=True) or {}, {}
    for k, (lo, hi) in FEATURES[disease].items():
        try: v = float(body[k])
        except (KeyError, TypeError, ValueError): return jsonify(error=f"{k} is required"), 400
        if not math.isfinite(v) or not lo <= v <= hi: return jsonify(error=f"{k} must be {lo}-{hi}"), 400
        if disease == "diabetes" and v == 0 and k in ("Glucose","BloodPressure","SkinThickness","Insulin","BMI"):
            v = np.nan  # 0 means not measured
        row[k] = v
    b = MODELS[disease]
    p = float(b["model"].predict_proba(pd.DataFrame([row]))[0, 1])
    return jsonify(predictedClass=int(p >= .5), probability=p, modelUsed=b["name"])

if __name__ == "__main__":
    app.run(host="127.0.0.1", port=5000)
