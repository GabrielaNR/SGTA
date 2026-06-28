/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.sgta.dao;

import br.com.sgta.model.AnaliseOleo;
import br.com.sgta.util.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;

/**
 *
 * @author gabri
 */
public class AnaliseDAO {
    public int inserir(AnaliseOleo a){
        String sql = 
                """
                INSERT INTO analise_oleo
                (
                    transformador_id,
                    data_coleta,
                    laboratorio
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
            
            PreparedStatement ps = conn.prepareStatement(
                    sql,
                    PreparedStatement.RETURN_GENERATED_KEYS
                    );
            
            ps.setInt(1, a.getIdTrafo());
            ps.setDate(2, new Date(a.getDataColeta().getTime()));
            ps.setString(3, a.getLaboratorio());
            
            ps.executeUpdate();
            
            ResultSet rs = ps.getGeneratedKeys();
            
            int idGerado = -1;
            
            if(rs.next()){
                idGerado = rs.getInt(1);
            }
            
            rs.close();
            ps.close();
            conn.close();
            
            return idGerado;

        }
        
        catch(Exception e){
            throw new RuntimeException(e);
        }
        
    }
    
}
