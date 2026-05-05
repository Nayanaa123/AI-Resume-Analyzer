# Resume AI-Analyzer  

## Overview  
Resume AI-Analyzer is a Java-based web application built using Spring Boot and Vanilla JavaScript to automate resume screening. The system extracts content from resumes in multiple formats and performs keyword-based analysis against predefined job role requirements.

It helps identify candidate suitability by comparing technical skills, detecting missing competencies, and providing structured feedback.

---

## Objectives  
- Automate the resume screening process  
- Reduce manual effort in candidate shortlisting  
- Improve accuracy using keyword and synonym matching  
- Provide actionable feedback for skill improvement  

---

## Key Features  

### Automated Text Extraction  
Uses Apache Tika to extract text from PDF and DOCX files into searchable content.

### Keyword Matching Engine  
Implements a rule-based system to detect:
- Exact keywords  
- Synonyms (e.g., C++ and CPP)  
- Related technical skills  

### Role-Based Analysis  
Supports predefined roles such as:
- Java Developer  
- Data Analyst  
- Frontend Developer  

### Compatibility Score  
Calculates how well a resume matches a selected job role.

### Skill Gap Identification  
Highlights missing skills and suggests areas for improvement.

---

## Technology Stack  

**Backend:**  
- Java 17  
- Spring Boot 3.x  

**Frontend:**  
- HTML5  
- CSS3  
- JavaScript (ES6)  

**Libraries & Tools:**  
- Apache Tika  
- Spring Web (REST APIs)  
- Maven  

---

## Project Structure  

```
Resume-AI-Analyzer/
│── src/
│── pom.xml
│── README.md
│── Loginn.png
│── dashboards.png
│── result.png
```

---

## Installation and Setup  

### Prerequisites  
- Java 17 or higher  
- Maven  
- IDE (IntelliJ / Eclipse / VS Code)  

### Steps  

1. Clone the repository  
```
git clone https://github.com/your-username/resume-ai-analyzer.git
```

2. Navigate to project folder  
```
cd resume-ai-analyzer
```

3. Build the project  
```
mvn clean install
```

4. Run the application  
```
mvn spring-boot:run
```

5. Open in browser  
```
http://localhost:8080
```

---

## Usage  

1. Login to the application  
2. Upload a resume (PDF/DOCX)  
3. Select a job role  
4. View analysis results:
   - Match score  
   - Extracted skills  
   - Missing skills  
   - Suggestions  

---

## System Interface  

### User Authentication  
Secure login interface to access the system  

### Dashboard  
Allows resume upload and role selection  

### Analysis Result  
Displays compatibility score and skill insights  

---

## Screenshots  

### Login Page  
![Login](Loginn.png)

### Dashboard  
![Dashboard](dashboardd.png)

### Result Page  
![Result](result.png)

---

## Future Enhancements  

- Machine Learning integration for smarter analysis  
- NLP-based semantic understanding  
- Resume ranking system  
- Database integration  
- Multi-language support  

---

## Conclusion  

Resume AI-Analyzer demonstrates a practical implementation of resume screening using Java and Spring Boot. It showcases backend processing, frontend integration, and document parsing in a real-world application.
