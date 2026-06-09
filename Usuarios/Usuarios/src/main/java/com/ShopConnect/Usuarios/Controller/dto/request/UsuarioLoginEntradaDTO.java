package com.ShopConnect.Usuarios.Controller.dto.request;

public class UsuarioLoginEntradaDTO {
    private String email;
    private String password;
    
    public UsuarioLoginEntradaDTO() {}
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}