# HealthGuard AI 🏥🤖

### AI-Based Early Disease Risk Prediction System

```{=html}
<p align="center">
```
`<img src="images/healthguard-overview.webp" alt="HealthGuard AI application overview" width="100%">`{=html}
```{=html}
</p>
```
```{=html}
<p align="center">
```
`<em>`{=html}An AI-powered academic project for preliminary heart
disease and diabetes risk assessment.`</em>`{=html}
```{=html}
</p>
```
HealthGuard AI is an AI-powered healthcare application designed to
provide preliminary risk predictions for selected diseases using patient
health parameters and machine learning algorithms.

The project initially focuses on **Heart Disease Prediction** and
**Diabetes Risk Prediction**. It combines a Java Spring Boot backend, a
Python Flask-based machine learning service, and a web-based frontend to
create an integrated healthcare risk assessment platform.

> **Disclaimer:** HealthGuard AI is an academic project. Its predictions
> are for educational and preliminary risk-assessment purposes only.
> They are not medical diagnoses and should not replace professional
> medical advice, testing, or treatment.

------------------------------------------------------------------------

## 📌 Table of Contents

-   [Overview](#-overview)
-   [Problem Statement](#-problem-statement)
-   [Project Objectives](#-project-objectives)
-   [Key Features](#-key-features)
-   [Supported Predictions](#-supported-predictions)
-   [Technology Stack](#-technology-stack)
-   [System Architecture](#-system-architecture)
-   [Application Screenshots](#-application-screenshots)
-   [How It Works](#-how-it-works)
-   [Machine Learning Approach](#-machine-learning-approach)
-   [Datasets](#-datasets)
-   [Model Evaluation](#-model-evaluation)
-   [Security Considerations](#-security-considerations)
-   [Installation and Setup](#-installation-and-setup)
-   [Project Structure](#-project-structure)
-   [Limitations](#-limitations)
-   [Future Enhancements](#-future-enhancements)
-   [Disclaimer](#-disclaimer)

------------------------------------------------------------------------

## 🔍 Overview

Healthcare conditions such as cardiovascular disease and diabetes can
develop over time and may not always show obvious symptoms during their
early stages.

HealthGuard AI explores how machine learning can analyze selected health
parameters and identify patterns associated with these conditions.

The application follows a modular architecture in which:

-   The **frontend** provides an interface for users to enter health
    information.
-   The **Java Spring Boot backend** manages application logic, user
    management, validation, and API communication.
-   The **Python Flask service** handles machine learning inference.
-   The **MySQL database** stores relevant application and prediction
    records.

The goal is to combine web development, backend engineering, database
management, and machine learning into one integrated academic project.

## 🎯 Problem Statement

Traditional healthcare assessments require professional evaluation and
appropriate medical tests. However, understanding health-related risk
factors and recognizing potentially concerning patterns can help people
become more aware of their health.

This project explores a software-based approach to preliminary
disease-risk assessment by using machine learning models trained on
publicly available medical datasets.

HealthGuard AI aims to make this process accessible through a web
application that accepts health-related inputs and returns a preliminary
prediction.

## 🎯 Project Objectives

-   Develop a web-based healthcare risk prediction application.
-   Implement machine learning models for heart disease and diabetes
    risk prediction.
-   Integrate Python-based machine learning with a Java backend.
-   Establish communication between application components using REST
    APIs.
-   Store user and prediction-related information using MySQL.
-   Evaluate model performance using standard classification metrics.
-   Follow basic application security and input-validation practices.

## ✨ Key Features

  -----------------------------------------------------------------------
  Feature                             Description
  ----------------------------------- -----------------------------------
  Heart Disease Prediction            Estimates preliminary
                                      cardiovascular disease risk using
                                      selected health parameters.

  Diabetes Risk Prediction            Estimates preliminary diabetes risk
                                      using relevant patient information.

  Machine Learning Integration        Uses trained classification models
                                      for prediction.

  REST API Communication              Connects the Java backend with the
                                      Python ML service.

  User Management                     Supports application-level user and
                                      authentication management.

  Prediction History                  Provides a foundation for storing
                                      and retrieving previous
                                      predictions.

  Risk Categorization                 Organizes prediction results into
                                      Low, Moderate, and High risk
                                      categories.

  Modular Architecture                Separates frontend, backend,
                                      database, and ML responsibilities.
  -----------------------------------------------------------------------

## 🩺 Supported Predictions

### 1. Heart Disease Risk Prediction

The heart disease module uses selected cardiovascular health parameters
to estimate the likelihood of heart disease based on patterns learned
from the training dataset.

### 2. Diabetes Risk Prediction

The diabetes module analyzes selected health and medical parameters to
estimate diabetes risk using a trained classification model.

Both modules are designed as separate prediction services within the
same application.

## 🛠️ Technology Stack

### Frontend

-   HTML5
-   CSS3
-   JavaScript

### Backend

-   Java
-   Spring Boot
-   RESTful APIs
-   Spring Security

### Machine Learning Service

-   Python
-   Flask
-   Scikit-learn
-   Pandas
-   NumPy

### Database

-   MySQL

### Authentication and Security

-   Spring Security
-   BCrypt password hashing
-   JWT/session-based authentication
-   Role-based access control

### Communication

-   REST APIs
-   JSON

## 🏗️ System Architecture

HealthGuard AI follows a modular, service-oriented architecture. The
Java backend handles the main application workflow, while the Python
service performs machine learning predictions.

``` mermaid
flowchart TD
    A[User] --> B[Frontend<br/>HTML CSS JavaScript]
    B --> C[Java Backend<br/>Spring Boot]
    C --> D[Authentication and<br/>Business Logic]
    D --> E[MySQL Database]
    D --> F[REST API Request]
    F --> G[Python ML Service<br/>Flask]
    G --> H[Data Preprocessing]
    H --> I[Trained ML Models]
    I --> J[Prediction Result]
    J --> G
    G --> K[JSON Response]
    K --> C
    C --> B
    B --> L[Display Risk Result]
```

### Component Responsibilities

**1. Frontend**

Provides the user interface for: - Entering patient health parameters. -
Selecting the required prediction module. - Submitting prediction
requests. - Viewing prediction results.

**2. Java Backend -- Spring Boot**

Responsible for: - Managing application requests. - Handling
authentication and authorization. - Validating incoming data. - Managing
user-related operations. - Communicating with the Python ML service. -
Managing database operations and prediction records.

**3. Python ML Service -- Flask**

Responsible for: - Loading trained machine learning models. -
Preprocessing incoming prediction data. - Performing model inference. -
Returning prediction results and probabilities in JSON format.

**4. MySQL Database**

Used for managing application data, including user information and
prediction history.

## 🖥️ Application Screenshots

### Application Workflow

The following overview illustrates the main user journey, from login and
dashboard access to prediction processing, results, prediction history,
and administrator features.

```{=html}
<p align="center">
```
`<img src="images/healthguard-workflow.webp" alt="HealthGuard AI end-to-end application workflow" width="100%">`{=html}
```{=html}
</p>
```
### Main Interface and Prediction Screens

These screens present the dashboard, heart disease assessment form, and
prediction result interface.

```{=html}
<p align="center">
```
`<img src="images/healthguard-interface.webp" alt="HealthGuard AI dashboard, assessment form, and result screens" width="100%">`{=html}
```{=html}
</p>
```

------------------------------------------------------------------------

## ⚙️ How It Works

The application follows this general prediction workflow:

1.  **User Input:** The user enters the required health-related
    parameters.
2.  **Frontend Validation:** The application checks the submitted
    information.
3.  **Backend Processing:** The Java backend receives the request and
    performs server-side validation.
4.  **API Communication:** The backend sends the relevant information to
    the Python Flask service.
5.  **Data Preprocessing:** The ML service prepares the input using the
    preprocessing approach used during model training.
6.  **Model Prediction:** The trained machine learning model generates a
    prediction.
7.  **Result Processing:** The ML service returns the result and
    associated probability information where available.
8.  **Response Delivery:** The Java backend processes the response and
    sends it to the frontend.
9.  **Result Display:** The application displays the preliminary risk
    assessment to the user.

## 🧠 Machine Learning Approach

The project explores multiple supervised machine learning algorithms for
classification.

The algorithms considered include:

  -----------------------------------------------------------------------
  Algorithm                           Purpose
  ----------------------------------- -----------------------------------
  Logistic Regression                 Classification using a logistic
                                      function.

  Decision Tree                       Classification through
                                      decision-based rules.

  Random Forest                       Ensemble classification using
                                      multiple decision trees.

  Support Vector Machine (SVM)        Classification by identifying an
                                      optimal decision boundary.
  -----------------------------------------------------------------------

The models are trained using labeled datasets and evaluated to
understand their predictive performance.

The selected model should be based on evaluation results rather than
accuracy alone.

## 📊 Datasets

The project uses publicly available datasets for its initial prediction
modules.

### Heart Disease Dataset

**Source:** UCI Cleveland Heart Disease Dataset

-   303 patient records.
-   14 attributes used in the project.
-   Contains cardiovascular-related medical information.
-   Used for training and evaluating the heart disease classification
    model.

### Diabetes Dataset

**Source:** PIMA Indians Diabetes Dataset

-   768 patient records.
-   Contains medical and diagnostic-related attributes.
-   Used for training and evaluating the diabetes classification model.

Dataset usage and preprocessing should be documented alongside the
corresponding model implementation.

## 📈 Model Evaluation

The project uses standard classification evaluation metrics to assess
model performance.

-   **Accuracy:** Measures the proportion of correctly classified
    observations.
-   **Precision:** Measures how many positive predictions were correct.
-   **Recall:** Measures how many actual positive cases were identified.
-   **F1-Score:** Combines precision and recall.
-   **Confusion Matrix:** Shows correct and incorrect classification
    outcomes.
-   **ROC-AUC:** Evaluates the model's ability to distinguish between
    classes across different thresholds.

The academic project report records the following ROC-AUC results:

  Prediction Module             Reported ROC-AUC
  --------------------------- ------------------
  Cardiovascular Prediction                0.937
  Diabetes Prediction                      0.872

These are results reported in the project documentation, not
independently verified clinical performance. Results may vary depending
on data preprocessing, train-test splitting, model selection, and
evaluation methodology.

## 🔐 Security Considerations

The application incorporates security-related mechanisms at the backend
level.

-   Password hashing using BCrypt.
-   Authentication and authorization through Spring Security.
-   JWT/session-based authentication.
-   Role-based access control.
-   Server-side input validation.
-   Controlled communication between application services.

Security implementations should be reviewed and tested before deployment
with real user information.

## 🚀 Installation and Setup

The following is a general setup outline. Exact commands and
configuration may vary depending on the current implementation.

### Prerequisites

Install the following:

-   Java Development Kit (JDK)
-   Maven
-   Python 3
-   MySQL Server
-   Node.js (only if required by the frontend implementation)
-   Git

### 1. Clone the Repository

``` bash
git clone https://github.com/YOUR-USERNAME/healthguard-ai.git
cd healthguard-ai
```

### 2. Configure the Database

Create a MySQL database for the application.

``` sql
CREATE DATABASE healthguard_ai;
```

Configure the database connection details in the Spring Boot application
configuration.

### 3. Set Up the Python ML Service

Navigate to the Python ML service directory.

``` bash
cd ml-service
```

Create and activate a virtual environment:

``` bash
python -m venv venv
```

Install the dependencies:

``` bash
pip install -r requirements.txt
```

Start the Flask application using the entry point configured in the
project.

### 4. Start the Java Backend

Navigate to the Spring Boot backend directory and run:

``` bash
mvn spring-boot:run
```

### 5. Launch the Frontend

Open the frontend entry page or use the frontend's configured
development server.

> **Note:** Update these instructions to match the actual directory
> names, environment variables, application ports, and startup commands
> in the repository before considering the setup guide complete.

## 📁 Project Structure

The following is a suggested high-level structure for organizing the
project:

``` text
healthguard-ai/
│
├── frontend/
│   ├── index.html
│   ├── css/
│   ├── js/
│   └── assets/
│
├── backend/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       └── resources/
│   └── pom.xml
│
├── ml-service/
│   ├── models/
│   ├── preprocessing/
│   ├── app.py
│   └── requirements.txt
│
├── datasets/
│
├── docs/
│
├── .gitignore
└── README.md
```

*This is an illustrative structure. Adjust it to reflect the actual
repository.*

## ⚠️ Limitations

The current project has several limitations:

-   The initial models rely on relatively small, publicly available
    datasets.
-   Dataset characteristics may not represent every population or
    clinical setting.
-   The predictions depend on the quality and completeness of the
    supplied input.
-   The system does not replace professional medical evaluation.
-   The initial implementation focuses on selected diseases rather than
    comprehensive healthcare assessment.
-   Real-time electronic health record integration is not part of the
    initial scope.
-   Prediction explanations and patient-level interpretability can be
    improved.

## 🔮 Future Enhancements

Potential improvements include:

-   **Explainable AI:** Integrating SHAP or LIME to explain model
    predictions.
-   **Additional Disease Modules:** Expanding the system to support more
    health conditions.
-   **Improved Machine Learning:** Experimenting with advanced
    classification and deep learning approaches.
-   **Cloud Deployment:** Deploying application services on AWS or
    Microsoft Azure.
-   **Containerization:** Using Docker for consistent deployment.
-   **Healthcare Integration:** Exploring FHIR-based interoperability
    with healthcare systems.
-   **Wearable Integration:** Exploring health data collection from
    wearable devices.
-   **Healthcare Assistant:** Adding a conversational interface for
    general health information.

These are planned enhancements and should not be considered existing
features unless implemented.

## ⚖️ Disclaimer

HealthGuard AI is developed as an academic and educational project to
explore the integration of machine learning with web application
development.

It is not a clinically validated medical device, diagnostic system, or
substitute for consultation with qualified healthcare professionals.

The application must not be used to make medical decisions, diagnose
diseases, or determine treatment.

------------------------------------------------------------------------

## 👨‍💻 Author

**Jay Pratap Singh**

B.Tech -- Computer Science and Engineering\
Amity University

GitHub: [Your GitHub Profile](https://github.com/YOUR-USERNAME)

------------------------------------------------------------------------

⭐ If you find this project interesting, consider giving the repository
a star!

**HealthGuard AI --- Exploring the intersection of Artificial
Intelligence and Healthcare.**
