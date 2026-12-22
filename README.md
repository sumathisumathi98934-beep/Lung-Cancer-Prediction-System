# Lung Cancer Prediction System

A Java-based machine learning web application that predicts Low, Medium, or High lung cancer-related categories using patient attributes from a selected dataset. The system also provides prediction history, model evaluation, visual analytics, and an AI-powered chatbot.

> **Disclaimer:** This project is developed for educational purposes only. It is not a medical diagnostic tool and must not be used for medical decisions.

## Project Overview

The Lung Cancer Prediction System uses machine learning algorithms to classify input records into three categories: Low, Medium, and High.

The application allows users to enter patient-related attributes and receive a predicted dataset category. It stores prediction history in MySQL and provides a dashboard to view prediction statistics.

A locally running Ollama language model powers the AI chatbot, which provides general educational information.

## Features

- Patient attribute input form.
- Lung cancer-related category prediction.
- Random Forest classification model.
- Comparison of four machine learning algorithms.
- Dataset preprocessing and analysis.
- Duplicate feature combination analysis.
- Five-fold cross-validation.
- Accuracy, Precision, Recall, and F1-score evaluation.
- Confusion matrix visualization.
- Prediction history stored in MySQL.
- Dashboard with statistics and charts.
- AI chatbot using Ollama.
- Model evaluation dashboard.

## Technologies Used

### Backend
- Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA
- Maven
- REST APIs

### Machine Learning
- Weka
- Random Forest
- Decision Tree
- Logistic Regression
- Support Vector Machine (SVM)

### Database
- MySQL
- Hibernate
- JPA

### Frontend
- HTML
- CSS
- JavaScript
- Bootstrap 5
- Thymeleaf
- Chart.js

### AI Integration
- Ollama
- Qwen 2.5 7B Instruct

### Development Tools
- Spring Tool Suite (STS)
- Postman
- Git
- GitHub

## System Architecture

The application follows a layered architecture:

1. **Presentation Layer:** HTML, CSS, JavaScript, Bootstrap, Thymeleaf, and Chart.js provide the user interface and visualizations.

2. **Application Layer:** Spring Boot handles REST APIs, application logic, prediction requests, and communication between components.

3. **Machine Learning Layer:** Weka loads the trained Random Forest model and performs classification.

4. **Database Layer:** MySQL stores prediction history and related information using Spring Data JPA.

5. **AI Integration Layer:** Ollama runs the Qwen 2.5 7B Instruct model locally to provide chatbot responses.

## Machine Learning Model Evaluation

Four classification algorithms were evaluated using five-fold cross-validation on 152 unique feature combinations.

| Algorithm | Accuracy |
|---|---:|
| Random Forest | 96.71% |
| Logistic Regression | 96.05% |
| Decision Tree | 94.74% |
| SVM | 94.74% |

Random Forest was selected as the final model based on its observed performance.

**Important:** These results are dataset-specific cross-validation results. They do not establish real-world clinical accuracy or guarantee performance on new populations.

## Project Structure

```text
LungCancerPrediction/
│
├── dataset/
│   ├── lung_cancer.csv
│   ├── lung_cancer_cleaned.csv
│   └── random_forest.model
│
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── controller/
│   │   │   ├── llm/
│   │   │   ├── ml/
│   │   │   ├── model/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── LungCancerPredictionApplication.java
│   │   │
│   │   └── resources/
│   │       └── templates/
│   │           ├── index.html
│   │           ├── history.html
│   │           └── model-evaluation.html
│   │
│   └── test/
│
├── .gitignore
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## Installation and Setup

### Prerequisites

Install the following:

- Java JDK 21
- MySQL
- Maven
- Spring Tool Suite or another Java IDE
- Ollama

### 1. Clone the Repository

```bash
git clone https://github.com/sumathisumathi98934-beep/Lung-Cancer-Prediction-System.git
```

Open the downloaded project folder.

### 2. Create the MySQL Database

Open MySQL and execute:

```sql
CREATE DATABASE lung_cancer_db;
```

### 3. Configure Database Connection

Create a local `application.properties` file inside:

```text
src/main/resources/
```

Add your own MySQL configuration:

```properties
spring.application.name=LungCancerPrediction

spring.datasource.url=jdbc:mysql://localhost:3306/lung_cancer_db
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

Set the `DB_PASSWORD` environment variable to your own MySQL password.

Do not upload your actual database password to GitHub.

### 4. Configure Ollama

Install Ollama and download the model:

```bash
ollama pull qwen2.5:7b-instruct
```

Make sure the Ollama service is running.

Verify the model is available:

```bash
ollama list
```

### 5. Run the Application

Open the project in Spring Tool Suite.

Wait for Maven dependencies to download.

Run:

```text
LungCancerPredictionApplication.java
```

The Spring Boot application starts on port 8080.

### 6. Open the Application

Visit:

```text
http://localhost:8080/dashboard
```

Other application pages:

- Dashboard: `/dashboard`
- Model Evaluation: `/model-evaluation`
- Prediction History: `/history`

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/predict` | Predicts a category |
| POST | `/api/llm/ask` | Sends a question to the AI chatbot |
| GET | `/api/history/stats` | Retrieves prediction statistics |

The prediction endpoint accepts an array of 23 numeric feature values in the expected dataset column order.

## Screenshots

Add screenshots of your running application in a folder named `screenshots`.

Suggested screenshots:

1. Dashboard
2. Prediction input form
3. Prediction result
4. Prediction history
5. Model evaluation comparison
6. Confusion matrix visualization
7. AI chatbot

After adding the screenshots, you can display them here using Markdown:

```markdown
![Dashboard](screenshots/dashboard.png)
![Prediction Result](screenshots/prediction.png)
![Model Evaluation](screenshots/model-evaluation.png)
```

## Future Improvements

- Improve model evaluation using an independent test dataset.
- Validate model performance on additional datasets.
- Improve input validation and error handling.
- Enhance the dashboard and user experience.
- Add authentication and user management.

## Educational Disclaimer

This application is an academic machine learning project. Its output represents classifications learned from the selected dataset, not a clinically validated estimate of an individual's likelihood of developing lung cancer.

It must not replace professional medical advice, diagnosis, or treatment.