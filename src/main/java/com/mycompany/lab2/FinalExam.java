/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab2;

/**
 *
 * @author 6241246
 */
public class FinalExam extends GradedActivity {
    int numQuestions;
    double pointsEach;
    int numMissed;

    public FinalExam(int numQuestions, int numMissed) {
        this.numQuestions = numQuestions;
        this.numMissed = numMissed;
        pointsEach = 100 / numQuestions;
        double numericScore = 100 - (numMissed * pointsEach);
        setScore(numericScore);
    }

    public int getNumQuestions() {
        return numQuestions;
    }

    public double getPointsEach() {
        return pointsEach;
    }
    
}
