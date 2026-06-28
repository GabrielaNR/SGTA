/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.sgta.dao;

import br.com.sgta.util.Conexao;
import java.sql.*;


/**
 *
 * @author gabri
 */
public class UsuarioDAO {
    
    public boolean autenticar(String login, String senha){
        
        try{
            Connection conn = Conexao.conectar();
            String sql = """
                            SELECT *
                            FROM    USUARIO
                            WHERE login=?
                            AND senha=?
                         
                         """;
            
            PreparedStatement stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, login);
            stmt.setString(2, senha);
            
            ResultSet rs = stmt.executeQuery();
            
            boolean existe = rs.next();
            
            conn.close();
            
            return existe;
            
        }
        catch(Exception e){
            throw new RuntimeException(e);
        }
    }
    
}
