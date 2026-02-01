package com.designpatterns.flyweight.texteditor;

import java.awt.Color;

public class TextEditorDemo {
    public static void main(String[] args) {
        Document document = new Document();
        String text = "This is a sample text with repeated characters";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            document.addCharacter(ch, "Arial", 12, Color.BLACK, 0, i);
        }

        document.display();
        System.out.println("Unique character objects created: " + LetterFactory.getCacheSize());
    }
}
