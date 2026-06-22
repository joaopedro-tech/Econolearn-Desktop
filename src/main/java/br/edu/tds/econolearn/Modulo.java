package br.edu.tds.econolearn;

public class Modulo {
    private int id;
    private int cursoId;
    private int ordem;
    private String titulo;
    private String descricao;
    private String videoUrl;

    // Construtor padrão
    public Modulo() {}

    // Construtor completo para cadastro/edição
    public Modulo(int cursoId, int ordem, String titulo, String descricao, String videoUrl) {
        this.cursoId = cursoId;
        this.ordem = ordem;
        this.titulo = titulo;
        this.descricao = descricao;
        this.videoUrl = videoUrl;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getCursoId() { return cursoId; }
    public void setCursoId(int cursoId) { this.cursoId = cursoId; }

    public int getOrdem() { return ordem; }
    public void setOrdem(int ordem) { this.ordem = ordem; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getVideoUrl() { return videoUrl; }
    public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }
}