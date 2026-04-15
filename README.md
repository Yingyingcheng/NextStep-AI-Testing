# NextStep-AI Testing Suite

Automated Selenium testing suite to verify the uptime and functionality of the NextStep-AI application.

## 🚀 Overview
This project uses **Java 17**, **Maven**, and **Selenium** to perform automated checks on the server deployed at `https://148.100.76.140/`.

## 📂 Project Structure
* `.github/workflows/nextstep-check.yml`: GitHub Actions configuration for the 6-hour cron job.
* `NextStepAITest.java`: Main Selenium test class.
* `pom.xml`: Project Object Model file containing dependencies.
```text

NextStep-AI-Testing/
├── .github/
│   └── workflows/
│       └── nextstep-check.yml
├── src/
│   └── main/
│       └── java/
│           └── NextStepAITest.java
├── pom.xml
└── README.md

```

## 🛠 Setup & Local Running
1. Ensure you have **JDK 17** and **Maven** installed.
2. Run the test using:
   ```bash
   mvn clean compile exec:java
   ```

## 🤖 Automation
The test runs automatically every 6 hours via GitHub Actions. 
* **Schedule:** `0 */6 * * *`
* **Manual Trigger:** Enabled via the "Actions" tab on GitHub.
