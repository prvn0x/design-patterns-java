package com.designpatterns.flyweight.texteditor;

import java.awt.Color;

public class DocumentCharacter implements ILetter {
    private final char character;     // Intrinsic
    private final String fontType;    // Intrinsic
    private final int fontSize;       // Intrinsic
    private final Color color;        // Intrinsic

    public DocumentCharacter(char character, String fontType, int fontSize, Color color) {
        this.character = character;
        this.fontType = fontType;
        this.fontSize = fontSize;
        this.color = color;
    }

    @Override
    public void display(int row, int column) {
        System.out.println("Displaying '" + character + "' at (" + row + "," + column +
                          ") with font " + fontType + " size " + fontSize);
    }
}
