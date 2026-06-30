package com.mx.Animales.controller.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"username","mensaje","jwt","status"})
public record AuthResponse (String username,String mensaje,String jwt,boolean status){

}
