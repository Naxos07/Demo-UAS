package filmproject.controller;

import filmproject.dao.FilmDAO;
import filmproject.dao.FilmDAOImpl;
import filmproject.model.Film;

import java.awt.Image;
import java.io.File;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class FilmController {

    private final FilmDAO filmDAO = new FilmDAOImpl();
    
    
    private static final int COVER_WIDTH = 60;
    private static final int COVER_HEIGHT = 85;

    
    public void tampilkanDataKeTabel(JTable tblFilm) {
        if (tblFilm == null) return;
        
        List<Film> listFilm = filmDAO.getAllFilms();
        refreshTabelData(tblFilm, listFilm);
    }

    
    public void tampilkanDataFilterKeTabel(JTable tblFilm, List<String> genreTerpilih, String statusTerpilih) {
        if (tblFilm == null) return;

        List<Film> listFilm = filmDAO.getFilteredFilms(genreTerpilih, statusTerpilih);
        refreshTabelData(tblFilm, listFilm);
    }

    
    private void refreshTabelData(JTable tblFilm, List<Film> listFilm) {
        DefaultTableModel model = (DefaultTableModel) tblFilm.getModel();
        model.setRowCount(0);
        isiTabel(model, listFilm);
    }

    
    private void isiTabel(DefaultTableModel model, List<Film> listFilm) {
        if (listFilm == null) return;

        for (Film film : listFilm) {
            ImageIcon imgIcon = dapatkanCoverFilm(film.getPathCover());

            model.addRow(new Object[]{
                imgIcon,
                film.getJudul(),
                (film.getGenre() != null) ? film.getGenre().getNameGenre() : "-",
                film.getRating(),
                "View | Delete",
                film.getStatus()
            });
        }
    }

   
    private ImageIcon dapatkanCoverFilm(String path) {
        if (path == null || path.trim().isEmpty()) {
            return null;
        }

        
        String[] kandidatPath = {
            "src/" + path,
            "src/" + path + ".jpg",
            "src/" + path + ".jpeg",
            ("src/" + path).replace(".jpg", ".jpeg")
        };

        for (String lokasi : kandidatPath) {
            File file = new File(lokasi);
            if (file.exists()) {
                Image imgRaw = new ImageIcon(file.getAbsolutePath()).getImage();
                Image imgScaled = imgRaw.getScaledInstance(COVER_WIDTH, COVER_HEIGHT, Image.SCALE_SMOOTH);
                return new ImageIcon(imgScaled);
            }
        }
        return null; 
    }
}