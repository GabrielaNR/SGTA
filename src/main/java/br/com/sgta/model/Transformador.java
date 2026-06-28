/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.sgta.model;

/**
 *
 * @author gabri
 */
public class Transformador {
    
    private int id;
    private String tag;
    private String localizacao;
    private int potencia;
    private String fabricante;
    private int anoFabricacao;
    private String status;

    public Transformador(){
    }
    
    public Transformador(
        int id,
        String tag,
        String localizacao,
        int potencia,
        String fabricante,
        int anoFabricacao,
        String status
    ){
        this.id = id;
        this.tag = tag;
        this.localizacao = localizacao;
        this.potencia = potencia;
        this.fabricante = fabricante;
        this.anoFabricacao = anoFabricacao;
        this.status = status;
    }

    @Override
    public String toString(){
        return tag;
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public int getAnoFabricacao() {
        return anoFabricacao;
    }

    public void setAnoFabricacao(int anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    
}
