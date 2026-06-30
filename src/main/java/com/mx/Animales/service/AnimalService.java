package com.mx.Animales.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.mx.Animales.dao.AnimalDao;
import com.mx.Animales.dto.Respuesta;
import com.mx.Animales.entidad.Animal;
import com.mx.Animales.metodos.Metodos;

@Service//indica que esta clase es un servicio y tiene la logica de la aplicacion
public class AnimalService implements Metodos {
    @Autowired //indica que se esta inyectando una instancia o bean de una clase 
    AnimalDao animalDao;

	@Override
	public Respuesta guardar(Animal animal) {
		Respuesta rs = new Respuesta();
	    if(animalDao.existsById(animal.getIdAnimal())) {
	        rs.setMensaje("El animal no se registor por que su id ya existe");
	        rs.setSuccess(false);
	        rs.setObj(animal.getIdAnimal());
	        return rs;
	    }
	    for(Animal a:animalDao.findAll()) {
	        if(animal.getNombre().equalsIgnoreCase(a.getNombre())) {
	            rs.setMensaje("El animal no se guardo por que su nombre ya existe");
	            rs.setSuccess(false);
	            rs.setObj(a);
	            return rs;
	        }	
	    }
		animalDao.save(animal);
		rs.setMensaje("El animal se agrego a la base de datos");
		rs.setSuccess(true);
		rs.setObj(animal);
		return rs;
	}

	@Override
	public Respuesta editar(Animal animal) {
        Respuesta rs = new Respuesta();
        if(animalDao.existsById(animal.getIdAnimal())) {
            animalDao.save(animal);
            rs.setMensaje("El animal ha sido editado");
            rs.setSuccess(true);
            rs.setObj(animal);
            return rs;
        }
        rs.setMensaje("El animal que tratas de editar no existe");
        rs.setSuccess(false);
        rs.setObj(animal.getIdAnimal());
        return rs;
	}

	@Override
	public Respuesta eliminar(Animal animal) {
		Respuesta rs = new Respuesta();
		if(animalDao.existsById(animal.getIdAnimal())) {
		    rs.setObj(animalDao.findById(animal.getIdAnimal()));
			animalDao.delete(animal);
		    rs.setMensaje("El animal ha sido eliminado");
		    rs.setSuccess(true);
		    return rs;
		}
		rs.setMensaje("El animal que tratas de eliminar no existe");
		rs.setSuccess(false);
		rs.setObj(animal.getIdAnimal());
		return rs;
	}

	@Override
	public Respuesta buscar(Animal animal) {
		Respuesta rs = new Respuesta();
		animal = animalDao.findById(animal.getIdAnimal()).orElse(null);
		if(animal == null) {
		    rs.setMensaje("El animal que tratas de buscar no existe");
		    rs.setSuccess(false);
		    rs.setObj(null);
		}else {
		    rs.setMensaje("El animal ha sido encontrado");
		    rs.setSuccess(true);
		    rs.setObj(animal);
		}
		return rs;
	}

	@Override
	public List<Animal> mostrar() {
		List<Animal> animales = (List<Animal>) animalDao.findAll();
		return animales;
	}
}
