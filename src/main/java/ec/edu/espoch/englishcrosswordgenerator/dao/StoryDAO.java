package ec.edu.espoch.englishcrosswordgenerator.dao;

import ec.edu.espoch.englishcrosswordgenerator.model.Story;

public interface StoryDAO extends GenericDAO<Story> {

    Story findByTitle(String title);
}