package com.mx.Animales.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.mx.Animales.controller.dto.AuthLoginRequest;
import com.mx.Animales.controller.dto.AuthResponse;
import com.mx.Animales.dao.UsuarioSeguridadDao;
import com.mx.Animales.entidadSeguridad.UserSeguridad;
import com.mx.Animales.utils.JwtUtils;

@Service
public class UserDetailsServiceSeguridad implements UserDetailsService {
    @Autowired
    UsuarioSeguridadDao dao;
    
    @Autowired
    PasswordEncoder passwordEncoder;
    
    @Autowired
    JwtUtils jwtUtils;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		UserSeguridad user = dao.findByUsername(username).orElseThrow(
				            ()-> new UsernameNotFoundException("El usuario "+ username+" no existe"));
		List<SimpleGrantedAuthority>listaPermisos = new ArrayList<>();
		
		user.getRoles().stream()
		    .forEach(role -> listaPermisos.add(new SimpleGrantedAuthority("ROLE_"+role.getRoleName())));
		
		user.getRoles().stream()
		    .flatMap(role ->role.getPermisos().stream())
		    .forEach(permiso->listaPermisos.add(new SimpleGrantedAuthority(permiso.getPermisoName())));
		
		return new User(user.getUsername(),user.getPassword(),true,true,true,true, listaPermisos);
	}
	
	public void guardar(UserSeguridad usuario) {
	    usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
	    dao.save(usuario);
	}
	
	public AuthResponse loginUser(AuthLoginRequest authLoginRequest) {
	    String userName = authLoginRequest.username();
	    String password = authLoginRequest.password();
	    Authentication authentication = this.authenticate(userName,password);
	    SecurityContextHolder.getContext().setAuthentication(authentication);
	    String accessToken = jwtUtils.createToken(authentication);
	    AuthResponse authResponse = new AuthResponse(userName,"user logueado con exito", accessToken, true);
	    
		return authResponse;	
	}
	
	public Authentication authenticate(String username,String password) {
	    UserDetails userDetails = this.loadUserByUsername(username);
	    if(userDetails == null) {
	        throw new BadCredentialsException("Usuario o contraseña invalidos");
	        
	    }
	    if(!passwordEncoder.matches(password, userDetails.getPassword())) {
	    	throw new BadCredentialsException("Contraseña invalida");
	    }
	    
	    return new UsernamePasswordAuthenticationToken(username,userDetails.getPassword(),userDetails.getAuthorities());
	}
    
    
}
