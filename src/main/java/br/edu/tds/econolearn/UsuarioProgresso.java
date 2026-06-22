package br.edu.tds.econolearn;

import java.sql.Timestamp;

public class UsuarioProgresso {

    private int id;
    private int usuarioId;
    private int moduloId;
    private boolean concluido;
    private Timestamp dataConclusao;
    
    // Novas variáveis para exibir na tabela
    private String nomeUsuario;
    private String nomeModulo;

    public UsuarioProgresso() {
    }

    public UsuarioProgresso(int usuarioId, int moduloId, boolean concluido, Timestamp dataConclusao) {
        this.usuarioId = usuarioId;
        this.moduloId = moduloId;
        this.concluido = concluido;
        this.dataConclusao = dataConclusao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public int getModuloId() {
        return moduloId;
    }

    public void setModuloId(int moduloId) {
        this.moduloId = moduloId;
    }

    public boolean isConcluido() {
        return concluido;
    }

    public void setConcluido(boolean concluido) {
        this.concluido = concluido;
    }

    public Timestamp getDataConclusao() {
        return dataConclusao;
    }

    public void setDataConclusao(Timestamp dataConclusao) {
        this.dataConclusao = dataConclusao;
    }

    // Getters e Setters das novas variáveis
    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public String getNomeModulo() {
        return nomeModulo;
    }

    public void setNomeModulo(String nomeModulo) {
        this.nomeModulo = nomeModulo;
    }
}