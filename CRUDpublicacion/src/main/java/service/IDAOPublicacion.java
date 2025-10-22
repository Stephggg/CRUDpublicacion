// src/main/java/service/IDAOPublicacion.java
package service;

import model.Publicacion;
import java.util.List;

public interface IDAOPublicacion {
    List<Publicacion> getAll();
    void insert(Publicacion publicacion);
    void update(Publicacion publicacion);
    void delete(Publicacion publicacion);
    Publicacion findById(Long id);
}
