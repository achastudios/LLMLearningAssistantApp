package com.example.llmlearningassistantapp.model;

// This class stores the request data sent to the backend
public class LlmRequest {

    // These variables store the request values
    private String studentName;
    private String topic;
    private String lessonIntro;
    private String question;
    private String selectedAnswer;
    private String correctAnswer;
    private String utility;

    // This constructor sets the request values
    public LlmRequest(String studentName,
                      String topic,
                      String lessonIntro,
                      String question,
                      String selectedAnswer,
                      String correctAnswer,
                      String utility) {
        this.studentName = studentName;
        this.topic = topic;
        this.lessonIntro = lessonIntro;
        this.question = question;
        this.selectedAnswer = selectedAnswer;
        this.correctAnswer = correctAnswer;
        this.utility = utility;
    }

    // These getter methods return the stored values
    public String getStudentName() {
        return studentName;
    }

    public String getTopic() {
        return topic;
    }

    public String getLessonIntro() {
        return lessonIntro;
    }

    public String getQuestion() {
        return question;
    }

    public String getSelectedAnswer() {
        return selectedAnswer;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public String getUtility() {
        return utility;
    }
}