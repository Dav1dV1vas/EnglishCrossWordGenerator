module ec.edu.espoch.englishcrosswordgenerator {
    requires javafx.controls;
    requires javafx.fxml;

    opens ec.edu.espoch.englishcrosswordgenerator to javafx.fxml;
    opens ec.edu.espoch.englishcrosswordgenerator.controller to javafx.fxml;

    exports ec.edu.espoch.englishcrosswordgenerator;
    exports ec.edu.espoch.englishcrosswordgenerator.app;
    exports ec.edu.espoch.englishcrosswordgenerator.controller;
    exports ec.edu.espoch.englishcrosswordgenerator.model;
    exports ec.edu.espoch.englishcrosswordgenerator.dao;
    exports ec.edu.espoch.englishcrosswordgenerator.dao.impl;
    exports ec.edu.espoch.englishcrosswordgenerator.service;
    exports ec.edu.espoch.englishcrosswordgenerator.structures;
    exports ec.edu.espoch.englishcrosswordgenerator.util;
}