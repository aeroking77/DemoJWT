package com.mx.Animales.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.mx.Animales.entidad.Animal;

@Repository
public interface AnimalDao extends JpaRepository<Animal, Integer> {

}
