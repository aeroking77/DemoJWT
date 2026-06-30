package com.mx.Animales.metodos;

import java.util.List;

import com.mx.Animales.dto.Respuesta;
import com.mx.Animales.entidad.Animal;

public interface Metodos {
    public Respuesta guardar(Animal animal);
    
    public Respuesta editar(Animal animal);
    
    public Respuesta eliminar(Animal animal);
    
    public Respuesta buscar(Animal animal);
    
    public List<Animal> mostrar();
}
