package filmproject.dao;

import filmproject.config.DBConnection;
import filmproject.model.Film;
import filmproject.model.Genre;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FilmDAOImpl implements FilmDAO {

    @Override
    public List<Film> getAllFilms() {

        List<Film> listFilm = new ArrayList<>();

        String sql =
                "SELECT f.idfilms, f.judul, f.idgenre, f.rating, " +
                "f.pathcover, f.status, g.namegenre " +
                "FROM films f " +
                "JOIN genres g ON f.idgenre = g.idgenres";

        try (Connection conn = DBConnection.koneksiDB();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Genre genre = new Genre(
                        rs.getInt("idgenre"),
                        rs.getString("namegenre")
                );

                Film film = new Film(
                        rs.getInt("idfilms"),
                        rs.getString("judul"),
                        genre,
                        rs.getDouble("rating"),
                        rs.getString("pathcover"),
                        rs.getString("status")
                );

                listFilm.add(film);
            }

        } catch (SQLException e) {
            System.err.println("Gagal mengambil data film: " + e.getMessage());
        }

        return listFilm;
    }

    @Override
    public List<Film> getFilteredFilms(
            List<String> genreTerpilih,
            String statusTerpilih) {

        List<Film> listFilm = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
                "SELECT f.idfilms, f.judul, f.idgenre, f.rating, " +
                "f.pathcover, f.status, g.namegenre " +
                "FROM films f " +
                "JOIN genres g ON f.idgenre = g.idgenres " +
                "WHERE 1=1 "
        );

        
        if (!genreTerpilih.isEmpty()) {

            sql.append("AND g.namegenre IN (");

            for (int i = 0; i < genreTerpilih.size(); i++) {

                sql.append("?");

                if (i < genreTerpilih.size() - 1) {
                    sql.append(",");
                }
            }

            sql.append(") ");
        }

        
        if (!statusTerpilih.equalsIgnoreCase("All")) {
            sql.append("AND f.status = ? ");
        }

        try (Connection conn = DBConnection.koneksiDB();
             PreparedStatement ps =
                     conn.prepareStatement(sql.toString())) {

            int index = 1;

            for (String genre : genreTerpilih) {
                ps.setString(index++, genre);
            }

            if (!statusTerpilih.equalsIgnoreCase("All")) {
                ps.setString(index++, statusTerpilih);
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Genre genre = new Genre(
                        rs.getInt("idgenre"),
                        rs.getString("namegenre")
                );

                Film film = new Film(
                        rs.getInt("idfilms"),
                        rs.getString("judul"),
                        genre,
                        rs.getDouble("rating"),
                        rs.getString("pathcover"),
                        rs.getString("status")
                );

                listFilm.add(film);
            }

        } catch (SQLException e) {
            System.err.println("Gagal melakukan filter film: " + e.getMessage());
        }

        return listFilm;
    }
}