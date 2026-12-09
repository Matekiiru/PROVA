package br.com.loja.model;

public class Usuario implements java.io.Serializable {
    private final int id;
    private final String nome, email;
    public Usuario(int id, String nome, String email) { this.id = id; this.nome = nome; this.email = email; }
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
}
