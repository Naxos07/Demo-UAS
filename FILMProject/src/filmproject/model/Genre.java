/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package filmproject.model;

public class Genre {
    private int idGenres;
    private String nameGenre;

    public Genre(int idGenres, String nameGenre) {
        this.idGenres = idGenres;
        this.nameGenre = nameGenre;
    }

    public int getIdGenres() { return idGenres; }
    public String getNameGenre() { return nameGenre; }
}
