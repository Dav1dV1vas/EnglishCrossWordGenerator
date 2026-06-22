package ec.edu.espoch.englishcrosswordgenerator.service;

import ec.edu.espoch.englishcrosswordgenerator.dao.StoryDAO;
import ec.edu.espoch.englishcrosswordgenerator.dao.impl.StoryDAOImpl;
import ec.edu.espoch.englishcrosswordgenerator.model.Story;
import ec.edu.espoch.englishcrosswordgenerator.util.ValidationUtil;
import java.util.ArrayList;

public class StoryService {

    private final StoryDAO storyDAO;

    public StoryService() {
        this.storyDAO = new StoryDAOImpl();
    }

    public void saveStory(Story story) {
        if (validateStory(story)) {
            storyDAO.save(story);
        }
    }

    public void updateStory(Story story) {
        if (validateStory(story)) {
            storyDAO.update(story);
        }
    }

    public void deleteStory(int id) {
        storyDAO.delete(id);
    }

    public ArrayList<Story> getStories() {
        return storyDAO.findAll();
    }

    public Story findByTitle(String title) {
        if (ValidationUtil.isEmpty(title)) {
            return null;
        }

        return storyDAO.findByTitle(title.trim());
    }

    public boolean validateStory(Story story) {
        if (story == null) {
            return false;
        }

        return ValidationUtil.isValidStory(story.getTitle(), story.getContent());
    }
}