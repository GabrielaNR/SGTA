/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.sgta.dao;

import br.com.sgta.model.PCB;
import br.com.sgta.util.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author gabri
 */
public class PcbDAO {
    public void inserir(PCB p){
                String sql = 
                """
                INSERT INTO pcb
                (
                    analise_id,
                    resultado,
                    recomendacoes
                )
                VALUES
                (
                    ?,
                    ?,
                    ?
                )
                """;
        
        try{
            Connection conn = Conexao.conectar();
            
            PreparedStatement ps = conn.prepareStatement(sql);
            
            ps.setInt(1, p.getIdAnalise());
            ps.setString(2, p.getResultado());
            ps.setString(3, p.getRecomendacoes());
            
            ps.execute();
            ps.close();
            conn.close();

        }
        
        catch(Exception e){
            throw new RuntimeException(e);
        }
        
    }
    
}
    
    

