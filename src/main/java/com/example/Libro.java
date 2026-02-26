package com.example;

public class Libro {

private String titulo;
private String autor;
private int paginas;

//libro 1
public Libro(){
titulo = "Desconocido";
autor = "Anónimo";
paginas = 0;


}
//libro 2
public Libro(String titulo, String autor){
    this.titulo = titulo;
    this.autor = autor;
    paginas = 0;


}
//libro 3
public Libro (String titulo, String autor, int paginas){
    this.titulo = titulo;
    this.autor = autor;
    this.paginas = paginas;
}

public void mostrarDetalles(){
        System.out.println("Libro: " + titulo + " | Autor: " + autor + " | Páginas: " + paginas);
    
}

}
