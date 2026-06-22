package ec.edu.espoch.englishcrosswordgenerator.dao;

import java.util.ArrayList;

public interface GenericDAO<T> {

    void save(T object);

    ArrayList<T> findAll();

    T findById(int id);

    void update(T object);

    void delete(int id);
}