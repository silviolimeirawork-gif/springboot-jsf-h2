package com.example.demo.controller;

import com.example.demo.entity.Usuario;
import com.example.demo.service.UsuarioService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.util.List;

@Component
@ViewScoped
public class UsuarioBean implements Serializable {
    
    private Usuario usuario;
    private List<Usuario> usuarios;
    
    @Autowired
    private UsuarioService usuarioService;
    
    @PostConstruct
    public void init() {
        usuario = new Usuario();
        carregarUsuarios();
    }
    
    public void salvar() {
        usuarioService.save(usuario);
        usuario = new Usuario();
        carregarUsuarios();
    }
    
    public void editar(Usuario usuario) {
        this.usuario = usuario;
    }
    
    public void deletar(Long id) {
        usuarioService.delete(id);
        carregarUsuarios();
    }
    
    private void carregarUsuarios() {
        usuarios = usuarioService.findAll();
    }
    
    // Getters e Setters
    public Usuario getUsuario() {
        return usuario;
    }
    
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    
    public List<Usuario> getUsuarios() {
        return usuarios;
    }
}
