package ec.edu.espoch.englishcrosswordgenerator.dao;

import ec.edu.espoch.englishcrosswordgenerator.model.WordItem;

public interface WordDAO extends GenericDAO<WordItem> {

    WordItem findByWord(String word);
}