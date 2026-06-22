package ec.edu.espoch.englishcrosswordgenerator.service;

import ec.edu.espoch.englishcrosswordgenerator.model.Crossword;
import ec.edu.espoch.englishcrosswordgenerator.model.WordItem;
import java.util.ArrayList;

public interface CrosswordGenerator {

    Crossword generate(ArrayList<WordItem> words);
}