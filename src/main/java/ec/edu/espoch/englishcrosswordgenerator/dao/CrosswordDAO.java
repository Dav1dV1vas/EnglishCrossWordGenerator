package ec.edu.espoch.englishcrosswordgenerator.dao;

import ec.edu.espoch.englishcrosswordgenerator.model.Crossword;

public interface CrosswordDAO extends GenericDAO<Crossword> {

    Crossword findByTitle(String title);
}