package com.designpatterns.flyweight.texteditor;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class Document {
    private List<CharacterContext> characters = new ArrayList<>();

    public void addCharacter(char ch, String font, int size, Color color, int row, int col) {
        ILetter letter = LetterFactory.createLetter(ch, font, size, color);
        characters.add(new CharacterContext(letter, row, col));
    }

    public void display() {
        for (CharacterContext context : characters) {
            context.display();
        }
    }

    private static class CharacterContext {
        private final ILetter letter;
        private final int row, column; // Extrinsic data

        CharacterContext(ILetter letter, int row, int column) {
            this.letter = letter;
            this.row = row;
            this.column = column;
        }

        void display() {
            letter.display(row, column);
        }
    }
}
