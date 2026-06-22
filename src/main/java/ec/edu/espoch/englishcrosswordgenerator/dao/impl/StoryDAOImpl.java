package ec.edu.espoch.englishcrosswordgenerator.dao.impl;

import ec.edu.espoch.englishcrosswordgenerator.dao.StoryDAO;
import ec.edu.espoch.englishcrosswordgenerator.model.Story;
import java.util.ArrayList;

public class StoryDAOImpl implements StoryDAO {

    private static final ArrayList<Story> stories = new ArrayList<>();
    private static int nextId = 1;

    @Override
    public void save(Story story) {
        if (story != null) {
            if (story.getId() == 0) {
                story.setId(nextId++);
            }

            stories.add(story);
        }
    }

    @Override
    public ArrayList<Story> findAll() {
        return new ArrayList<>(stories);
    }

    @Override
    public Story findById(int id) {
        for (Story story : stories) {
            if (story.getId() == id) {
                return story;
            }
        }

        return null;
    }

    @Override
    public Story findByTitle(String title) {
        if (title == null) {
            return null;
        }

        for (Story story : stories) {
            if (story.getTitle() != null && story.getTitle().equalsIgnoreCase(title.trim())) {
                return story;
            }
        }

        return null;
    }

    @Override
    public void update(Story updatedStory) {
        if (updatedStory == null) {
            return;
        }

        for (int i = 0; i < stories.size(); i++) {
            if (stories.get(i).getId() == updatedStory.getId()) {
                stories.set(i, updatedStory);
                return;
            }
        }
    }

    @Override
    public void delete(int id) {
        stories.removeIf(story -> story.getId() == id);
    }
}