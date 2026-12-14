/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dam.di;

/**
 *
 * @author anton
 */
public class Anime {
    private String titulo;
    private String estudio;
    private int anioEstreno;
    private int numEpisodios;
    private double miNota;
    private String genero;
    private String estado;
    private boolean recomendado;

    public Anime(String titulo, String estudio, int anioEstreno, int numEpisodios, double miNota, String genero, String estado, boolean recomendado) {
        this.titulo = titulo;
        this.estudio = estudio;
        this.anioEstreno = anioEstreno;
        this.numEpisodios = numEpisodios;
        this.miNota = miNota;
        this.genero = genero;
        this.estado = estado;
        this.recomendado = recomendado;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getEstudio() {
        return estudio;
    }

    public void setEstudio(String estudio) {
        this.estudio = estudio;
    }

    public int getAnioEstreno() {
        return anioEstreno;
    }

    public void setAnioEstreno(int anioEstreno) {
        this.anioEstreno = anioEstreno;
    }

    public int getNumEpisodios() {
        return numEpisodios;
    }

    public void setNumEpisodios(int numEpisodios) {
        this.numEpisodios = numEpisodios;
    }

    public double getMiNota() {
        return miNota;
    }

    public void setMiNota(double miNota) {
        this.miNota = miNota;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public boolean isRecomendado() {
        return recomendado;
    }

    public void setRecomendado(boolean recomendado) {
        this.recomendado = recomendado;
    }

    @Override
    public String toString() {
        return "Anime{" + "titulo=" + titulo + ", estudio=" + estudio + ", anioEstreno=" + anioEstreno + ", numEpisodios=" + numEpisodios + ", miNota=" + miNota + ", genero=" + genero + ", estado=" + estado + ", recomendado=" + recomendado + '}';
    }
    
    
}
