package com.arhizmei.students.Model;

public class Student {
    int id;
    String surname;
    String name;
    String faculty;
    double averageScore;

    public Student() {
    }

    public Student(int id, String surname, String name, String faculty, double averageScore) {
        this.id = id;
        this.surname = surname;
        this.name = name;
        this.faculty = faculty;
        this.averageScore = averageScore;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFaculty() {
        return faculty;
    }

    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }

    public double getAverageScore() {
        return averageScore;
    }

    public void setAverageScore(double averageScore) {
        this.averageScore = averageScore;
    }


}
