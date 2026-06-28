
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.sgta.model;

/**
 *
 * @author gabri
 */
public class FisicoQuimico {
    private int id;
    private int idAnalise;
    private String aspectoVisual;
    private float tensaoInterfacial;
    private float densidade;
    private String cor;
    private float neutralizacao;
    private float teorAgua;
    private float rigidezDieletrica;
    private float fpDieletrica;
    private String recomendacoes;
    private String status;
    
    public FisicoQuimico(){
        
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

    public String getAspectoVisual() {
        return aspectoVisual;
    }

    public void setAspectoVisual(String aspectoVisual) {
        this.aspectoVisual = aspectoVisual;
    }

    public float getTensaoInterfacial() {
        return tensaoInterfacial;
    }

    public void setTensaoInterfacial(float tensaoInterfacial) {
        this.tensaoInterfacial = tensaoInterfacial;
    }

    public float getDensidade() {
        return densidade;
    }

    public void setDensidade(float densidade) {
        this.densidade = densidade;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public float getNeutralizacao() {
        return neutralizacao;
    }

    public void setNeutralizacao(float neutralizacao) {
        this.neutralizacao = neutralizacao;
    }

    public float getTeorAgua() {
        return teorAgua;
    }

    public void setTeorAgua(float teorAgua) {
        this.teorAgua = teorAgua;
    }

    public float getRigidezDieletrica() {
        return rigidezDieletrica;
    }

    public void setRigidezDieletrica(float rigidezDieletrica) {
        this.rigidezDieletrica = rigidezDieletrica;
    }

    public float getFpDieletrica() {
        return fpDieletrica;
    }

    public void setFpDieletrica(float fpDieletrica) {
        this.fpDieletrica = fpDieletrica;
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
