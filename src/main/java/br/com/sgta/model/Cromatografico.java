/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.sgta.model;

/**
 *
 * @author gabri
 */
public class Cromatografico {
    private int id;
    private int idAnalise;
    private float h2;
    private float ch4;
    private float c2h2;
    private float c2h4;
    private float c2h6;
    private float co;
    private float co2;
    private float o2;
    private float n2;
    private float totalGases;
    private float totalComb;
    private String recomendacoes;
    private String status;
    
    public Cromatografico(){
    
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdAnalise() {
        return idAnalise;
    }

    public void setIdAnalise(int idAnalise) {
        this.idAnalise = idAnalise;
    }

    public float getH2() {
        return h2;
    }

    public void setH2(float h2) {
        this.h2 = h2;
    }

    public float getCh4() {
        return ch4;
    }

    public void setCh4(float ch4) {
        this.ch4 = ch4;
    }

    public float getC2h2() {
        return c2h2;
    }

    public void setC2h2(float c2h2) {
        this.c2h2 = c2h2;
    }

    public float getC2h4() {
        return c2h4;
    }

    public void setC2h4(float c2h4) {
        this.c2h4 = c2h4;
    }

    public float getC2h6() {
        return c2h6;
    }

    public void setC2h6(float c2h6) {
        this.c2h6 = c2h6;
    }

    public float getCo() {
        return co;
    }

    public void setCo(float co) {
        this.co = co;
    }

    public float getCo2() {
        return co2;
    }

    public void setCo2(float co2) {
        this.co2 = co2;
    }

    public float getO2() {
        return o2;
    }

    public void setO2(float o2) {
        this.o2 = o2;
    }

    public float getN2() {
        return n2;
    }

    public void setN2(float n2) {
        this.n2 = n2;
    }

    public float getTotalGases() {
        return totalGases;
    }

    public void setTotalGases(float totalGases) {
        this.totalGases = totalGases;
    }

    public float getTotalComb() {
        return totalComb;
    }

    public void setTotalComb(float totalComb) {
        this.totalComb = totalComb;
    }

    public String getRecomendacoes() {
        return recomendacoes;
    }

    public void setRecomendacoes(String recomendacoes) {
        this.recomendacoes = recomendacoes;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    
    
}
