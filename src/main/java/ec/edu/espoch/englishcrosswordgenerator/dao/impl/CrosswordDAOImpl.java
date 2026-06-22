package ec.edu.espoch.englishcrosswordgenerator.dao.impl;

import ec.edu.espoch.englishcrosswordgenerator.dao.CrosswordDAO;
import ec.edu.espoch.englishcrosswordgenerator.model.Crossword;
import java.util.ArrayList;

public class CrosswordDAOImpl implements CrosswordDAO {

    private static final ArrayList<Crossword> crosswords = new ArrayList<>();
    private static int nextId = 1;

    @Override
    public void save(Crossword crossword) {
        if (crossword != null) {
            if (crossword.getId() == 0) {
                crossword.setId(nextId++);
            }

            crosswords.add(crossword);
        }
    }

    @Override
    public ArrayList<Crossword> findAll() {
        return new ArrayList<>(crosswords);
    }

    @Override
    public Crossword findById(int id) {
        for (Crossword crossword : crosswords) {
            if (crossword.getId() == id) {
                return crossword;
            }
        }

        return null;
    }

    @Override
    public Crossword findByTitle(String title) {
        if (title == null) {
            return null;
        }

        for (Crossword crossword : crosswords) {
            if (crossword.getTitle() != null && crossword.getTitle().equalsIgnoreCase(title.trim())) {
                return crossword;
            }
        }

        return null;
    }

    @Override
    public void update(Crossword updatedCrossword) {
        if (updatedCrossword == null) {
            return;
        }

        for (int i = 0; i < crosswords.size(); i++) {
            if (crosswords.get(i).getId() == updatedCrossword.getId()) {
                crosswords.set(i, updatedCrossword);
                return;
            }
        }
    }

    @Override
    public void delete(int id) {
        crosswords.removeIf(crossword -> crossword.getId() == id);
    }
}