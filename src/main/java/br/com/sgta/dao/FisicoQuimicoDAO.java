/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.sgta.dao;

import br.com.sgta.model.FisicoQuimico;
import br.com.sgta.util.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author gabri
 */
public class FisicoQuimicoDAO {
    public void inserir(FisicoQuimico f){
        String sql = 
                """
                
                INSERT INTO fisico_quimico
                (
                    analise_id,
                    aspecto_visual,
                    t_interfacial,
                    densidade,
                    cor,
                    neutralizacao,
                    teor_agua,
                    rigidez_dieletrica,
                    fp_dieletrica_90,
                    recomendacoes,
                    status
                )
                VALUES
                (
                    ?,
                    ?,
                    ?,
                    ?,
                    ?,
                    ?,
                    ?,
                    ?,
                    ?,
                    ?,
                    ?
                )
                
                """;
        try{
            
            Connection conn = Conexao.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, f.getIdAnalise());
            ps.setString(2, f.getAspectoVisual());
            ps.setFloat(3, f.getTensaoInterfacial());
            ps.setFloat(4, f.getDensidade());
            ps.setString(5, f.getCor());
            ps.setFloat(6, f.getNeutralizacao());
            ps.setFloat(7, f.getTeorAgua());
            ps.setFloat(8, f.getRigidezDieletrica());
            ps.setFloat(9, f.getFpDieletrica());
            ps.setString(10, f.getRecomendacoes());
            ps.setString(11, f.getStatus());
            
            ps.execute();
            ps.close();
            conn.close();
        }
        
        catch(Exception e){
            throw new RuntimeException(e);
        }
    }
    
}
