package br.edu.tds.econolearn;

/**
 * @author Joao Pedro Moraes da Silva
 */
public class Curso {

    private int id;
    private String nome;
    private String descricao;
    private String icone_url;

    public Curso() {
    }

    public Curso(String nome, String descricao, String icone_url) {
        this.nome = nome;
        this.descricao = descricao;
        this.icone_url = icone_url;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getIcone_url() {
        return icone_url;
    }

    public void setIcone_url(String icone_url) {
        this.icone_url = icone_url;
    }
}