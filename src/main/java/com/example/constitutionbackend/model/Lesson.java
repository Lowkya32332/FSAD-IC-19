package com.example.constitutionbackend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "lessons")
public class Lesson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String section;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;

    private Boolean verified = false;

    private Boolean rejected = false;

    @Column(columnDefinition = "TEXT")
    private String rejectionReason;

    private String articleReference;

    @Column(columnDefinition = "TEXT")
    private String caseLaw;

    @Column(columnDefinition = "TEXT")
    private String legalNote;

    @Column(columnDefinition = "TEXT")
    private String simplifiedExplanation;

    @Column(columnDefinition = "TEXT")
    private String example;

    private String difficulty;

    @Column(columnDefinition = "TEXT")
    private String educatorNote;

    private String educatorUpdatedAt;

    public Lesson() {}

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Boolean getVerified() {
        return verified;
    }

    public void setVerified(Boolean verified) {
        this.verified = verified;
    }

    public Boolean getRejected() {
        return rejected;
    }

    public void setRejected(Boolean rejected) {
        this.rejected = rejected;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }

    public String getArticleReference() {
        return articleReference;
    }

    public void setArticleReference(String articleReference) {
        this.articleReference = articleReference;
    }

    public String getCaseLaw() {
        return caseLaw;
    }

    public void setCaseLaw(String caseLaw) {
        this.caseLaw = caseLaw;
    }

    public String getLegalNote() {
        return legalNote;
    }

    public void setLegalNote(String legalNote) {
        this.legalNote = legalNote;
    }

    public String getSimplifiedExplanation() {
        return simplifiedExplanation;
    }

    public void setSimplifiedExplanation(String simplifiedExplanation) {
        this.simplifiedExplanation = simplifiedExplanation;
    }

    public String getExample() {
        return example;
    }

    public void setExample(String example) {
        this.example = example;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public String getEducatorNote() {
        return educatorNote;
    }

    public void setEducatorNote(String educatorNote) {
        this.educatorNote = educatorNote;
    }

    public String getEducatorUpdatedAt() {
        return educatorUpdatedAt;
    }

    public void setEducatorUpdatedAt(String educatorUpdatedAt) {
        this.educatorUpdatedAt = educatorUpdatedAt;
    }
}
