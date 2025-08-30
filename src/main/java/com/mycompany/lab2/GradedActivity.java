/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab2;

/**
 *
 * @author 6241246
 */
public class GradedActivity {
 double score;

    public void setScore(double score) {
        this.score = score;
    }

    public double getScore() {
        return score;
    }
    
    public char getGrade() {
        if (score <= 100 && score >= 90) {
            return 'A';
        }else if (score >= 80) {
            return 'B';
        }else if (score >= 70) {
            return 'C';
        }else if (score >= 60) {
            return 'D';
        }else if (score >=0) {
            return 'E';
        }else {
            return 'X';
        } 
    }   
}
