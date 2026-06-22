package ec.edu.espoch.englishcrosswordgenerator.service;

import ec.edu.espoch.englishcrosswordgenerator.dao.CrosswordDAO;
import ec.edu.espoch.englishcrosswordgenerator.dao.impl.CrosswordDAOImpl;
import ec.edu.espoch.englishcrosswordgenerator.model.Crossword;
import ec.edu.espoch.englishcrosswordgenerator.model.WordItem;
import java.util.ArrayList;

public class CrosswordService {

    private final CrosswordGenerator generator;
    private final CrosswordDAO crosswordDAO;

    public CrosswordService() {
        this.generator = new BasicCrosswordGenerator();
        this.crosswordDAO = new CrosswordDAOImpl();
    }

    public Crossword createCrossword(ArrayList<WordItem> words) {
        return generator.generate(words);
    }

    public void saveCrossword(Crossword crossword) {
        if (crossword != null) {
            crosswordDAO.save(crossword);
        }
    }

    public ArrayList<Crossword> getCrosswords() {
        return crosswordDAO.findAll();
    }

    public Crossword findByTitle(String title) {
        return crosswordDAO.findByTitle(title);
    }
}