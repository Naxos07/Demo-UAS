/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package filmproject.dao;

import filmproject.model.Film;
import java.util.List;

public interface FilmDAO {

    List<Film> getAllFilms();

    List<Film> getFilteredFilms(
            List<String> genreTerpilih,
            String statusTerpilih);
}