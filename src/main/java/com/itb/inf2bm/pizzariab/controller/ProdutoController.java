package com.itb.inf2bm.pizzariab.controller;

import com.itb.inf2bm.pizzariab.model.entity.Produto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/produto")
public class ProdutoController {

    List<Produto> produtos = new ArrayList<Produto>();

    @GetMapping
    public List<Produto> findAll() {

        Produto p1 = new Produto();
        p1.setDescricao("Pizza de calabresa com bastante cebola");
        p1.setNome("Pizza de calabresa");
        p1.setValorVenda(49.90);

        Produto p2 = new Produto();
        p2.setDescricao("Pizza de mussarela com bastante cebola queijo");
        p2.setNome("Pizza de mussarela");
        p2.setValorVenda(40.90);

        produtos.add(p1);
        produtos.add(p2);
        return produtos;


    }



}
