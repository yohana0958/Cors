package com.ProjetoLoginYohana.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ProjetoLoginYohana.Entities.Login;
import com.ProjetoLoginYohana.Repository.LoginRepository;

@Service
public class LoginService {

	@Autowired
    private LoginRepository repository;

    public Login salvar(Login login) {
        return repository.save(login);
    }
    
	public Login authenticated (String usuario, String senha) {
		Login user = repository.findByUsuario(usuario);
		
		if (user != null && user.getSenha().equals (senha)) {
			return user;
		}
		return null;
	}
}

