package com.ProjetoLoginYohana.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ProjetoLoginYohana.Entities.Produto;

public interface ProdutoRepository extends JpaRepository<Produto,Long> {
	List<Produto>findByDescricao(String descricao);
	List<Produto> findByNome (String nome);

}
