/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelos;

import java.util.ArrayList;

/**
 *
 * @author Mauricio
 */
public class Animes {

    private int id;
    private String titulo;
    private Estudio estudio;
    private ArrayList<Genero> generos;

    public Animes() {
    }

    public Animes(String titulo, Estudio estudio, ArrayList<Genero> generos) {
        this.titulo = titulo;
        this.estudio = estudio;
        this.generos = generos;
    }

    public Animes(int id, String titulo, Estudio estudio, ArrayList<Genero> generos) {
        this.id = id;
        this.titulo = titulo;
        this.estudio = estudio;
        this.generos = generos;
    }
    
    
    
    
    
    
    
    
    
    
    // GETTERS AND SETTERS

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Estudio getEstudio() {
        return estudio;
    }

    public void setEstudio(Estudio estudio) {
        this.estudio = estudio;
    }

    public ArrayList<Genero> getGeneros() {
        return generos;
    }

    public void setGeneros(ArrayList<Genero> generos) {
        this.generos = generos;
    }
   
        
}
