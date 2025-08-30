/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab2;

/**
 *
 * @author Rayan
 */
public class CourseGrades implements Analyzable{
    int numGrades = 4;
    GradedActivity[] grades = new GradedActivity[numGrades];
   

    public CourseGrades() {
    }
    
    public void setLb(GradedActivity lab) {
        grades[0] = lab;
    }
    
    public void setPassFailExam(PassFailExam passFailExam) {
        grades[1] = passFailExam;
    }
    
    public void setEssay(Essay essay) {
        grades[2] = essay;
    }
    
    public void setFinalExam(FinalExam finalExam) {
        grades[3] = finalExam;
    }

    @Override
public String toString() {
    return "Lab: " + grades[0].getScore() + " (" + grades[0].getGrade() + ")\n"
         + "Pass/Fail Exam: " + grades[1].getScore() + " (" + grades[1].getGrade() + ")\n"
         + "Essay: " + grades[2].getScore() + " (" + grades[2].getGrade() + ")\n"
         + "Final Exam: " + grades[3].getScore() + " (" + grades[3].getGrade() + ")";
}

    @Override
    public double getAverage() {
        
        return (grades[0].getScore() + grades[1].getScore() + grades[2].getScore() + grades[3].getScore()) / 4;
    }

    @Override
    public GradedActivity getHighest() {
         GradedActivity highest = grades[0];
        for (GradedActivity g : grades) {
            if (g.getScore() > highest.getScore()) {
                highest = g;
            }
        }
        return highest;
    }

    @Override
    public GradedActivity getLowest() {
        GradedActivity lowest = grades[0];
        for (GradedActivity g : grades) {
            if (g.getScore() < lowest.getScore()) {
                lowest = g;
            }
        }
        return lowest;
    }
    }