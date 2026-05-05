package com.ProjetoLoginYohana.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ProjetoLoginYohana.Entities.Login;

public interface LoginRepository extends JpaRepository<Login, Long> {
	Login findByUsuario(String usuario);
}