package com.wordsphere.app;

public class Word {
    public final String english;
    public final String oromo;
    public final String meaning;
    public final String example;

    public Word(String english, String oromo, String meaning, String example) {
        this.english = english;
        this.oromo = oromo;
        this.meaning = meaning;
        this.example = example;
    }
}
