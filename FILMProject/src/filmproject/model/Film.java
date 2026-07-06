package filmproject.model;

public class Film {

    private int idFilms;
    private String judul;
    private Genre genre;
    private double rating;
    private String pathCover;
    private String status;

    public Film(int idFilms, String judul, Genre genre,
                double rating, String pathCover, String status) {

        this.idFilms = idFilms;
        this.judul = judul;
        this.genre = genre;
        this.rating = rating;
        this.pathCover = pathCover;
        this.status = status;
    }

    public int getIdFilms() {
        return idFilms;
    }

    public String getJudul() {
        return judul;
    }

    public Genre getGenre() {
        return genre;
    }

    public double getRating() {
        return rating;
    }

    public String getPathCover() {
        return pathCover;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}