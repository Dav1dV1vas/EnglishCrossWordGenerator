package ec.edu.espoch.englishcrosswordgenerator.dao.impl;

import ec.edu.espoch.englishcrosswordgenerator.dao.WordDAO;
import ec.edu.espoch.englishcrosswordgenerator.model.WordItem;
import java.util.ArrayList;

public class WordDAOImpl implements WordDAO {

    private static final ArrayList<WordItem> words = new ArrayList<>();
    private static int nextId = 1;

    @Override
    public void save(WordItem word) {
        if (word != null) {
            if (word.getId() == 0) {
                word.setId(nextId++);
            }

            words.add(word);
        }
    }

    @Override
    public ArrayList<WordItem> findAll() {
        return new ArrayList<>(words);
    }

    @Override
    public WordItem findById(int id) {
        for (WordItem word : words) {
            if (word.getId() == id) {
                return word;
            }
        }

        return null;
    }

    @Override
    public WordItem findByWord(String value) {
        if (value == null) {
            return null;
        }

        for (WordItem word : words) {
            if (word.getWord() != null && word.getWord().equalsIgnoreCase(value.trim())) {
                return word;
            }
        }

        return null;
    }

    @Override
    public void update(WordItem updatedWord) {
        if (updatedWord == null) {
            return;
        }

        for (int i = 0; i < words.size(); i++) {
            if (words.get(i).getId() == updatedWord.getId()) {
                words.set(i, updatedWord);
                return;
            }
        }
    }

    @Override
    public void delete(int id) {
        words.removeIf(word -> word.getId() == id);
    }
}