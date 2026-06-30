package com.mx.Animales.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

import com.mx.Animales.config.filter.JwtTokenValidator;
import com.mx.Animales.service.UserDetailsServiceSeguridad;
import com.mx.Animales.utils.JwtUtils;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
	@Autowired
	JwtUtils jwtUtils;
	
	//la peticion se valida o procesa aqui,se crean los filtros y condiciones personalizadas para la autenticacion
	@Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity)throws Exception {
        return httpSecurity
        	   //Desabilita la proteccion CSRF(Cross-Site-Request-Forgery para los formularios)-Comun en apis rest
        	   .csrf(csrf -> csrf.disable())
        	   //Configura la autenticacion basica, siempre se ocupa usuario y contraseña
        	   .httpBasic(Customizer.withDefaults())
        	   //Esta politica de session maneja todas la peticiones con usuario y contraseña
        	   .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        	   .authorizeHttpRequests(http ->{
        		   http.requestMatchers(HttpMethod.POST,"/animales/crearUsuario").permitAll();
        		   http.requestMatchers(HttpMethod.POST,"/auth/login").permitAll();
        	       http.requestMatchers(HttpMethod.GET,"/animales/listar").permitAll();
        	       http.requestMatchers(HttpMethod.POST,"/animales/buscar").hasAnyAuthority("READ");
        	       http.requestMatchers(HttpMethod.POST,"/animales/guardar").hasAnyAuthority("CREATE");
        	       http.requestMatchers(HttpMethod.PUT,"/animales/editar").hasAnyAuthority("UPDATE");
        	       http.anyRequest().denyAll();
        	           }
        	       )
        	   .addFilterBefore(new JwtTokenValidator(jwtUtils),BasicAuthenticationFilter.class)
        	   .build();
    }
	
	//El authenticationmanager se va encargar de la gestion de la authenticacion
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception{
	    return authenticationConfiguration.getAuthenticationManager();	
	}
	
	//El authenticationManager llama al AuthenticationProvider el cual necesita dos elementos para funcionar
	//que son el UserDetailsService y un paswword encoder
	@Bean
	public AuthenticationProvider authenticationProvider(UserDetailsServiceSeguridad userDetailsServiceSeguridad)throws Exception{
	    DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsServiceSeguridad);
	    provider.setPasswordEncoder(passwordEncoder());
	    return provider;
	}
	
	//Se encarga de cifrar la contraseñas
	@Bean
	public PasswordEncoder passwordEncoder() {
	    return NoOpPasswordEncoder.getInstance();
	}
	
	@Bean
	public UserDetailsService userDetailsServiceMemory() {
	    List<UserDetails> userDetailsList = new ArrayList<>();
	    userDetailsList.add(User.withUsername("root")
	    		                .password("12345")
	    		                .roles("ADMIN")
	    		                .authorities("READ","CREATE","DELETE","UPDATE")
	    		                .build()
	    		                 );
	    userDetailsList.add(User.withUsername("antonio")
	    		                .password("1234")
	    		                .roles("USER")
	    		                .authorities("READ","CREATE")
	    		                .build()
	    		                 );
	    userDetailsList.add(User.withUsername("invitado")
	    		                .password("123")
	    		                .roles("INVITADO")
	    		                .authorities("READ")
	    		                .build()
	    		                 );
	    return new InMemoryUserDetailsManager(userDetailsList);
	}
	
}
