package com.project.resumeanalyzer.controller;

import org.apache.tika.Tika;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.*;

@RestController
@CrossOrigin
public class AnalyzerController {

    private final Tika tika = new Tika();

    // Role-based skills
    private final Map<String, List<String>> roleSkillsMap = Map.ofEntries(

        Map.entry("software_engineer", Arrays.asList("java", "python", "c++", "dsa", "git", "sql", "problem solving")),
        Map.entry("java_developer", Arrays.asList("java", "spring boot", "hibernate", "maven", "microservices", "mysql")),
        Map.entry("frontend_developer", Arrays.asList("html", "css", "javascript", "react", "angular", "bootstrap", "ui/ux")),
        Map.entry("full_stack_developer", Arrays.asList("java", "spring", "react", "javascript", "sql", "aws", "rest api")),
        Map.entry("python_developer", Arrays.asList("python", "django", "flask", "machine learning", "pandas", "numpy")),
        Map.entry("data_analyst", Arrays.asList("sql", "excel", "python", "tableau", "power bi", "statistics")),

        Map.entry("bpo_voice", Arrays.asList("communication", "english", "voice process", "active listening", "customer service")),
        Map.entry("bpo_non_voice", Arrays.asList("typing speed", "data entry", "ms office", "excel", "attention to detail")),
        Map.entry("customer_support", Arrays.asList("crm", "communication", "problem solving", "email etiquette", "empathy")),

        Map.entry("digital_marketing", Arrays.asList("seo", "sem", "social media", "google ads", "content writing", "analytics")),
        Map.entry("hr_recruiter", Arrays.asList("sourcing", "screening", "interviewing", "linkedin", "ats", "payroll"))
    );

    // 🔥 NEW: Learning suggestions map
    private final Map<String, String> learningMap = Map.ofEntries(
        Map.entry("spring boot", "Learn Spring Boot → Build REST APIs"),
        Map.entry("react", "Learn React → Build UI projects"),
        Map.entry("sql", "Practice SQL on LeetCode / HackerRank"),
        Map.entry("python", "Learn Python + Mini projects"),
        Map.entry("java", "Strengthen Core Java + OOP"),
        Map.entry("excel", "Learn Excel formulas & data analysis"),
        Map.entry("communication", "Practice spoken English + mock interviews"),
        Map.entry("aws", "Learn AWS basics (EC2, S3)"),
        Map.entry("javascript", "Practice JS + DOM + Projects")
    );

    @PostMapping("/analyze")
    public String analyze(
            @RequestParam(value = "file", required = false) MultipartFile file,
            @RequestParam("role") String role,
            @RequestParam("company") String company,
            @RequestParam(value = "resumeText", required = false) String resumeText) {

        String content = "";

        try {
            // 1. Extract resume text
            if (file != null && !file.isEmpty()) {
                content = tika.parseToString(file.getInputStream()).toLowerCase();
            } else if (resumeText != null) {
                content = resumeText.toLowerCase();
            } else {
                return "Error: No resume content provided.";
            }

            // 2. Get required skills
            List<String> requiredSkills = roleSkillsMap.getOrDefault(
                    role.toLowerCase(),
                    Arrays.asList("communication", "teamwork")
            );

            List<String> foundSkills = new ArrayList<>();
            List<String> missingSkills = new ArrayList<>();

            // 3. Match skills
            for (String skill : requiredSkills) {
                if (content.contains(skill.toLowerCase())) {
                    foundSkills.add(skill);
                } else {
                    missingSkills.add(skill);
                }
            }

            // 4. Calculate score
            int score = (foundSkills.size() * 100) / requiredSkills.size();

            // 5. Level
            String level = score > 75 ? "Advanced" : score > 50 ? "Intermediate" : "Beginner";

            // 6. Build result
            StringBuilder result = new StringBuilder();

            result.append("<h3>Analysis for ").append(company.toUpperCase()).append("</h3>");
            result.append("<b>Role:</b> ").append(role.replace("_", " ").toUpperCase()).append("<br><br>");

            result.append("<b>Match Score:</b> ").append(score).append("%<br>");
            result.append("<b>Level:</b> ").append(level).append("<br><br>");

            // Found skills
            result.append("<b>Skills Found:</b><br>");
            for(String skill : foundSkills){
                result.append("<span style='color:green'>✔ ").append(skill).append("</span><br>");
            }

            // Missing skills
            result.append("<br><b>Missing Skills:</b><br>");
            for(String skill : missingSkills){
                result.append("<span style='color:red'>✘ ").append(skill).append("</span><br>");
            }

            // Recommendation
            result.append("<br><b>Recommendation:</b><br>");
            if(score > 75){
                result.append("<span style='color:green'>✅ Ready to Apply!</span><br>");
            } else {
                result.append("<span style='color:red'>⚠ Improve missing skills</span><br>");
            }

            // 🔥 NEW: Suggestions
            result.append("<br><b>Suggestions to Improve:</b><br>");
            for(String skill : missingSkills){
                if(learningMap.containsKey(skill.toLowerCase())){
                    result.append("👉 ").append(learningMap.get(skill.toLowerCase())).append("<br>");
                }
            }

            return result.toString();

        } catch (Exception e) {
            return "Error processing request: " + e.getMessage();
        }
    }
}