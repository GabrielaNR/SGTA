/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.sgta.dao;

import br.com.sgta.model.Cromatografico;
import br.com.sgta.util.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author gabri
 */
public class CromatograficoDAO {
    public void inserir(Cromatografico c){
               String sql = 
                """
                
                INSERT INTO cromatografico
                (
                    analise_id,
                    h2,
                    ch4,
                    c2h2,
                    c2h4,
                    c2h6,
                    co,
                    co2,
                    o2,
                    n2,
                    total_gases,
                    total_comb,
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
                    ?,
                    ?,
                    ?,
                    ?
                )
                
                """;
        try{
            
            Connection conn = Conexao.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, c.getIdAnalise());
            ps.setFloat(2, c.getH2());
            ps.setFloat(3, c.getCh4());
            ps.setFloat(4, c.getC2h2());
            ps.setFloat(5, c.getC2h4());
            ps.setFloat(6, c.getC2h6());
            ps.setFloat(7, c.getCo());
            ps.setFloat(8, c.getCo2());
            ps.setFloat(9, c.getO2());
            ps.setFloat(10, c.getN2());
            ps.setFloat(11, c.getTotalGases());
            ps.setFloat(12, c.getTotalComb());
            ps.setString(13, c.getRecomendacoes());
            ps.setString(14, c.getStatus());
            
            ps.execute();
            ps.close();
            conn.close();
        }
        
        catch(Exception e){
            throw new RuntimeException(e);
        }
    
    }
    
}
