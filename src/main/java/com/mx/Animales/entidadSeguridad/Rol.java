package com.mx.Animales.entidadSeguridad;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ROLES")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Rol {
	@Id
	@Column(name = "ROLE_ID")
    private int roleId;
	@Column(name = "ROLE_NAME")
    private String roleName;
	
	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(
	    name = "ROLES_PERMISOS",
	    joinColumns = @JoinColumn(name = "ID_ROLE"),
	    inverseJoinColumns = @JoinColumn(name = "ID_PERMISO")
	)
	List<Permiso> permisos = new ArrayList<>();
}
