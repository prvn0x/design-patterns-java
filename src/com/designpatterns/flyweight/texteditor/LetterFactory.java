package com.designpatterns.flyweight.texteditor;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;

public class LetterFactory {
    private static Map<String, ILetter> characterCache = new HashMap<>();

    public static ILetter createLetter(char character, String fontType, int fontSize, Color color) {
        String key = character + "-" + fontType + "-" + fontSize + "-" + color.toString();

        if (!characterCache.containsKey(key)) {
            characterCache.put(key, new DocumentCharacter(character, fontType, fontSize, color));
        }

        return characterCache.get(key);
    }

    public static int getCacheSize() {
        return characterCache.size();
    }
}
