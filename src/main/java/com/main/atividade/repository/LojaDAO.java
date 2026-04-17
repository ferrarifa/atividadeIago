package com.main.atividade.repository;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import com.main.atividade.model.LojaBean;
import com.main.atividade.repository.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author Aluno
 */
public class LojaDAO {
    
    public List<LojaBean> verProd() {
        List<LojaBean> prod = new ArrayList();
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = null;
            ResultSet rs = null;
            
            stmt = conn.prepareStatement("SELECT * FROM produto");
            rs = stmt.executeQuery();
            
            while(rs.next()) {
                LojaBean loja = new LojaBean();
                loja.setId(rs.getInt("id"));
                loja.setNome(rs.getString("nome"));
                loja.setCategoria(rs.getString("categoria"));
                loja.setPreco(rs.getDouble("preco"));
                loja.setEstoque(rs.getInt("estoque"));
            }
        } catch(SQLException e ) {
            e.printStackTrace();
        }
        return prod;
    }
    
}
