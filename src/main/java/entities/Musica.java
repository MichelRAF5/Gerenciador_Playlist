package entities;

public final class Musica {
    private String titulo;
    private String artista;
    private Integer anoLancamento;

    // Construtor
    public Musica (String titulo, String artista, Integer anoLancamento) {
        this.titulo= titulo;
        this.artista= artista;
        this.anoLancamento= anoLancamento;
    }

    // Getters
    public String getArtista() {
        return artista;
    }

    public String getTitulo() {
        return titulo;
    }

    public Integer getAnoLancamento() {
        return anoLancamento;
    }

    // Setters
    public void setArtista(String artista) {
        this.artista = artista;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAnoLancamento(Integer anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    // to string
    @Override
    public String toString() {
        return "Título: "+titulo+" | Artista: "+artista+" | Ano: "+anoLancamento;
    }
}
