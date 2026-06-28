/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.sgta.dao;

import br.com.sgta.model.Transformador;
import br.com.sgta.util.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author gabri
 */
public class TransformadorDAO {
    public void inserir(Transformador t){
       /* inserir();
        listar();
        buscar();
        editar();
        excluir(); */
       String sql = 
               """
               INSERT INTO transformador
               (
                    tag,
                    localizacao,
                    potencia,
                    fabricante,
                    ano_fabricacao,
                    status
               )
               VALUES
               (
                    ?,
                    ?,
                    ?,
                    ?,
                    ?,
                    ?
               )
               """;
       
               try {
                   Connection con = Conexao.conectar();
                   PreparedStatement stmt = con.prepareStatement(sql);
                   
                   stmt.setString(
                           1,
                           t.getTag()
                   );
                   
                   stmt.setString(
                           2,
                           t.getLocalizacao()
                   );
                   
                   stmt.setInt(
                           3, 
                           t.getPotencia()
                   );
                   
                   stmt.setString(
                           4, 
                           t.getFabricante()
                   );
                   
                   stmt.setInt(
                           5, 
                           t.getAnoFabricacao()
                   );
                   
                   stmt.setString(
                           6, 
                           t.getStatus()
                   );
                   
                   stmt.execute();
                   stmt.close();
                   con.close();
                   System.out.println("Transformador salvo!"); 
               }
               
               catch(Exception e){
                   System.out.println(
                           e.getMessage()
                   );
               }
    };
    
    public List<Transformador> listar(){
        
        List<Transformador> lista = new ArrayList<>();
        String sql = "SELECT * FROM transformador";
        
        try{
            Connection con = Conexao.conectar();
            
            PreparedStatement stmt = con.prepareStatement(sql);
            
            ResultSet rs = stmt.executeQuery();
            
            while(rs.next()){
                Transformador t = new Transformador();
                t.setId(
                        rs.getInt("id")
                );
                
                t.setTag(
                        rs.getString("tag")
                );
                
                t.setLocalizacao(
                        rs.getString("localizacao")
                );
                
                t.setPotencia(
                        rs.getInt("potencia")
                );
                
                t.setFabricante(
                        rs.getString("fabricante")
                );
                
                t.setAnoFabricacao(
                        rs.getInt("ano_fabricacao")
                );
                
                t.setStatus(
                        rs.getString("status")
                );
                
                lista.add(t);
            }
            
            rs.close();
            stmt.close();
            con.close();
        }
        
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        
        return lista;
    }
    
    public void excluir(int idTransformador){
        try{
            Connection conn = Conexao.conectar();
            conn.setAutoCommit(false);
            
            try{
                String sql1 = """
                DELETE pcb
                FROM pcb
                INNER JOIN analise_oleo
                ON pcb.analise_id =
                analise_oleo.id
                WHERE analise_oleo.transformador_id=?
            """;

            PreparedStatement stmt1 =
                    conn.prepareStatement(sql1);

            stmt1.setInt(
                    1,
                    idTransformador
            );

            stmt1.execute();


                String sql2 = """
                    DELETE cromatografico
                    FROM cromatografico
                    INNER JOIN analise_oleo
                    ON cromatografico.analise_id=
                    analise_oleo.id
                    WHERE analise_oleo.transformador_id=?
                """;

            PreparedStatement stmt2 =
                    conn.prepareStatement(sql2);

            stmt2.setInt(
                    1,
                    idTransformador
            );

            stmt2.execute();


                String sql3 = """
                    DELETE FROM fisico_quimico
                    WHERE analise_id IN(

                        SELECT id

                        FROM analise_oleo

                        WHERE transformador_id=?

                    )
                """;

            PreparedStatement stmt3 =
                    conn.prepareStatement(sql3);

            stmt3.setInt(
                    1,
                    idTransformador
            );

            stmt3.execute();


                String sql4 = """
                    DELETE
                    FROM analise_oleo
                    WHERE transformador_id=?
                """;

            PreparedStatement stmt4 =
                    conn.prepareStatement(sql4);

            stmt4.setInt(
                    1,
                    idTransformador
            );

            stmt4.execute();


                String sql5 = """
                    DELETE
                    FROM transformador
                    WHERE id=?
                """;

            PreparedStatement stmt5 =
                    conn.prepareStatement(sql5);

            stmt5.setInt(
                    1,
                    idTransformador
            );

            stmt5.execute();

            conn.commit();

        }

        catch(Exception e){

            conn.rollback();

            throw e;
            }
            conn.close();
        }
        
        catch(Exception e){
            throw new RuntimeException(e);
        }
    }
}
