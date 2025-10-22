package test;

import model.Publicacion;
import service.DAOPublicacion;
import service.IDAOPublicacion;

import java.util.List;

public class Main {

    private static final IDAOPublicacion dao
            = new DAOPublicacion();

    public static void main(String[] args) {
        List<Publicacion> lista = dao.getAll();
        lista.forEach(System.out::println);
    }
}
