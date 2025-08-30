/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab2;

/**
 *
 * @author 6241246
 */
public class Essay extends GradedActivity{
    double grammer;
    double spelling;
    double correctLength;
    double content;

    public double getGrammer() {
        return grammer;
    }

    public void setGrammer(double grammer) {
        this.grammer = grammer;
    }

    public double getSpelling() {
        return spelling;
    }

    public void setSpelling(double spelling) {
        this.spelling = spelling;
    }

    public double getCorrectLength() {
        return correctLength;
    }

    public void setCorrectLength(double correctLength) {
        this.correctLength = correctLength;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double gr, double sp, double len, double cnt) {
        score = gr + sp + len + cnt;
    }

    public void setContent(double content) {
        this.content = content;
    } 
}
