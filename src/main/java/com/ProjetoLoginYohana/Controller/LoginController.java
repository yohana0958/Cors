package com.ProjetoLoginYohana.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ProjetoLoginYohana.Entities.Login;
import com.ProjetoLoginYohana.Repository.LoginRepository;
import com.ProjetoLoginYohana.Service.LoginService;

@RestController
@RequestMapping("/users")
public class LoginController {
	 private LoginService service;
	
    public LoginController(LoginService service) {
		this.service = service;
	}

	@PostMapping("/")
    public Login salvar(@RequestBody Login login) {
        return service.salvar(login);
    }

    @PostMapping ("/auth")
    public ResponseEntity<Login> post(@RequestBody Login loginDetails) {
        Login authenticatedUsuario = loginService.authenticated(loginDetails.getUsuario (), loginDetails.getSenha());
        
        if (authenticatedUsuario != null) {
        	authenticatedUsuario.setSenha(null);
        	return ResponseEntity.ok(authenticatedUsuario);
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

}






