package com.ProjetoLoginYohana.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ProjetoLoginYohana.Entities.Produto;
import com.ProjetoLoginYohana.Repository.ProdutoRepository;

@Service
public class ProdutoService {

	    @Autowired
	    private ProdutoRepository repository;

	    public Produto salvarProduto(Produto produto) {
	        if (produto.getPreco() < 0) {
	            produto.setPreco(0.0);
	        }
	        
	        return repository.save(produto);
	    }
	}



