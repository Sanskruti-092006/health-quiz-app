# 🩺 Health Quiz Application — Java

A fully featured console-based health quiz with a dataset of **43 questions**
across **5 categories** and **3 difficulty levels**.

---

## 📁 Project Structure

```
HealthQuiz/
├── README.md
├── src/
│   └── healthquiz/
│       ├── HealthQuizApp.java   ← Main entry point (UI + menu)
│       ├── QuizEngine.java      ← Quiz session logic & modes
│       ├── QuizDataset.java     ← 43-question dataset
│       ├── Question.java        ← Question model
│       └── QuizResult.java      ← Result storage & grading
└── out/                         ← Compiled .class files (after build)
```

---

## 🚀 How to Compile & Run

### Requirements
- Java 17 or higher (JDK)

### Compile
```bash
cd HealthQuiz
mkdir -p out
javac -d out src/healthquiz/*.java
```

### Run
```bash
java -cp out healthquiz.HealthQuizApp
```

---

## 🎮 Quiz Modes

| Mode            | Description                          |
|-----------------|--------------------------------------|
| Full Quiz       | All 43 questions (shuffled)          |
| Category Quiz   | Questions from one chosen category   |
| Quick Quiz      | 10 random questions                  |
| Difficulty Quiz | Filter by EASY / MEDIUM / HARD       |

---

## 📊 Dataset Overview

| Category       | Questions |
|----------------|-----------|
| Nutrition      | 12        |
| Fitness        | 10        |
| Mental Health  | 8         |
| General Health | 7         |
| First Aid      | 6         |
| **Total**      | **43**    |

| Difficulty | Count |
|------------|-------|
| EASY       | 15    |
| MEDIUM     | 18    |
| HARD       | 10    |

---

## ✨ Features

- ✅ 43 questions with 4 options each + detailed explanations  
- ✅ Instant right/wrong feedback after each answer  
- ✅ Coloured terminal output (ANSI)  
- ✅ Score report with letter grade & health status  
- ✅ Category-wise performance bar chart  
- ✅ "Areas to Improve" list  
- ✅ Quiz timer (time taken displayed in results)  
- ✅ Quit mid-quiz with `0`  

---

## 🏆 Grading Scale

| Score  | Grade | Status            |
|--------|-------|-------------------|
| ≥ 90%  | A+    | Health Champion   |
| ≥ 75%  | A     | Health Enthusiast |
| ≥ 60%  | B     | Health Aware      |
| ≥ 45%  | C     | Health Learner    |
| ≥ 30%  | D     | Below Average     |
| < 30%  | F     | Needs Improvement |

---

*Built with Java — no external dependencies required.*
