/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.sgta.model;
import java.util.Date;

/**
 *
 * @author gabri
 */
public class AnaliseOleo {
    private int id;
    private int idTrafo;
    private Date dataColeta;
    private String laboratorio;
    
    public AnaliseOleo(){
        
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdTrafo() {
        return idTrafo;
    }

    public void setIdTrafo(int idTrafo) {
        this.idTrafo = idTrafo;
    }

    public Date getDataColeta() {
        return dataColeta;
    }

    public void setDataColeta(Date dataColeta) {
        this.dataColeta = dataColeta;
    }

    public String getLaboratorio() {
        return laboratorio;
    }

    public void setLaboratorio(String laboratorio) {
        this.laboratorio = laboratorio;
    }
}
