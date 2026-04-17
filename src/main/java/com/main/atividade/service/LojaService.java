/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.main.atividade.service;

import com.main.atividade.model.LojaBean;
import com.main.atividade.repository.LojaDAO;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;

/**
 *
 * @author Aluno
 */
public class LojaService {

    @Autowired
    private LojaDAO repository;

    public List<LojaBean> verProd() {
        return repository.verProd();

    }

}
