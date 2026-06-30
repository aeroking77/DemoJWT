package com.mx.Animales.entidadSeguridad;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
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
@Table(name = "USUARIOS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserSeguridad {
	@Id
    private int id;
    private String username;
    private String password;
    @Column(name = "CUENTA_NO_EXPIRO")
    private int expiracion;
    @Column(name = "CUENTA_NO_BLOQUEADA")
    private int bloqueada;
    @Column(name = "CREDENCIAL_NO_EXPIRA")
    private int credencialExpirada;
    @Column(name = "ESTA_HABILITADA")
    private int habilitada;
    
    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinTable(
    		name = "USUARIOS_ROLES",
    		joinColumns = @JoinColumn(name ="USER_ID"),
    		inverseJoinColumns = @JoinColumn(name ="ID_ROLE")
    		)
    List<Rol>roles = new ArrayList<>();
}
