/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

/**
 *javier salazar gonzalez
 * @author javier
 */
public class Pelicula {
    public String codigo;
    public String titulo;
    public char formato;
    public int duracion;
    public String categoria;
    public String director;
    public boolean estreno;

    public Pelicula(String codigo, String titulo, char formato, int duracion, String categoria, String director, boolean estreno) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.formato = formato;
        this.duracion = duracion;
        this.categoria = categoria;
        this.director = director;
        this.estreno = estreno;
    }
   

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public char getFormato() {
        return formato;
    }

    public void setFormato(char formato) {
        this.formato = formato;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public boolean isEstreno() {
        return estreno;
    }

    public void setEstreno(boolean estreno) {
        this.estreno = estreno;
    }
    
    
}
