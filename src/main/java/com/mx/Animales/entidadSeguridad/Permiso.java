package com.mx.Animales.entidadSeguridad;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "PERMISOS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Permiso {
	@Id
	@Column(name = "PERMISO_ID")
    private int permisoId;
	@Column(name = "PERMISO_NAME")
    private String permisoName;

}
