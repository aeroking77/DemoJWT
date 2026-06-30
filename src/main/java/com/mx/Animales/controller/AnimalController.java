package com.mx.Animales.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Animales.dto.Respuesta;
import com.mx.Animales.entidad.Animal;
import com.mx.Animales.entidadSeguridad.UserSeguridad;
import com.mx.Animales.service.AnimalService;
import com.mx.Animales.service.UserDetailsServiceSeguridad;

@RestController//Indicae que esta calse es un controlador de tipo rest
@RequestMapping("animales")//indica el uso de los verbos http y crea parte de la url de la aplicacion
@CrossOrigin//indica que nuestra aplicacion tiene acceso a recibir y mandar peticiones http
public class AnimalController {
    @Autowired
    AnimalService service;
    
    @Autowired
    UserDetailsServiceSeguridad seguridad;
    
    @GetMapping("listar")
    public List<Animal> listar(){
    	return service.mostrar();
    }
    
    @PostMapping("guardar")
    public Respuesta guardar(@RequestBody Animal animal) {
    	return service.guardar(animal);
    }
    
    @PutMapping("editar")
    public Respuesta editar(@RequestBody Animal animal) {
    	return service.editar(animal);
    }
    
    @DeleteMapping("eliminar")
    public Respuesta eliminar(@RequestBody Animal animal) {
    	return service.eliminar(animal);
    }
    
    @PostMapping("buscar")
    public Respuesta buscar(@RequestBody Animal animal) {
    	return service.buscar(animal);
    }
    
    @PostMapping("crearUsuario")
    public void crear(@RequestBody UserSeguridad user) {
    	seguridad.guardar(user);
    }
}
