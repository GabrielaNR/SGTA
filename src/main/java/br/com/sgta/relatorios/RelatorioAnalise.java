/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.sgta.relatorios;
import br.com.sgta.util.Conexao;

import java.sql.Connection;

import java.util.HashMap;
import java.util.Map;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import java.io.InputStream;

/**
 *
 * @author gabri
 */
public class RelatorioAnalise {
    
        public static void gerar(
            int idAnalise
    ){

        try{

            Connection conn = Conexao.conectar();
            
        InputStream arquivo =
            RelatorioAnalise.class.getResourceAsStream(
                "/relatorios/relatorio_analise.jrxml"
        );

        System.out.println(
            RelatorioAnalise.class.getResource("/relatorios/relatorio_analise.jrxml"));
        
        if(arquivo==null){
            throw new RuntimeException(
                    "Arquivo relatorio_analise.jrxml não encontrado"
            );
        }
        
        JasperReport relatorio = JasperCompileManager.compileReport(arquivo);



            Map<String,Object> parametros =
                    new HashMap<>();

            parametros.put(
                    "ID_ANALISE",
                    idAnalise
            );

            JasperPrint print =
                    JasperFillManager.fillReport(
                            relatorio,
                            parametros,
                            conn
                    );
            
            String nome = "relatorio_" + idAnalise + ".pdf";

            JasperExportManager.exportReportToPdfFile(
                    print,
                    nome
            );
            
            java.awt.Desktop.getDesktop().open(new java.io.File(nome));

            conn.close();

        }

        catch(Exception e){

            //throw new RuntimeException(e);
            
            e.printStackTrace();

            Throwable causa = e;

            while(causa.getCause() != null){
                causa = causa.getCause();
            }

            System.out.println(
                "\nERRO REAL:\n"
                + causa.getMessage()
            );

        }

    }

    
    
}
