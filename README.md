# AI-Based Early Disease Risk Prediction System
Heart disease and diabetes risk estimates. **Academic demonstration, not a medical device.**

Browser -> Spring Boot (8080, JWT, MySQL) -> Flask ML service (5000)

## Run
Needs Java 17, Maven, Python 3.10-3.12 and a running MySQL 8.

    cd ml-service
    python -m venv .venv
    source .venv/bin/activate        # Windows: .venv\Scripts\activate
    pip install -r requirements.txt
    python train.py                  # downloads data, trains, writes metrics.json
    python app.py

In a second terminal:

    cd backend
    export DB_USER=root DB_PASSWORD=yourpassword
    export JWT_SECRET=replace-with-a-random-string-of-32-or-more-characters
    export ADMIN_EMAIL=admin@example.com ADMIN_PASSWORD=choose-a-strong-one   # optional
    mvn spring-boot:run

On Windows PowerShell use `$env:DB_PASSWORD="..."` instead of `export`. Open http://localhost:8080

## ML notes
- Imputation, scaling and encoding sit inside one pipeline, fitted on training folds only.
- The model is chosen by cross-validated ROC-AUC; the test set is only for reporting.
- Heart data uses the original UCI codes (cp 1-4, slope 1-3, thal 3/6/7).
- The datasets are small, old and from narrow populations.

## Not yet included
EDA plots, outlier treatment, model metrics on the admin screen, automated tests, HTTPS.
