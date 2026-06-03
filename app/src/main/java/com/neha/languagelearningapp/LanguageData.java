package com.neha.languagelearningapp;


import java.util.HashMap;

public class LanguageData {

    // Returns words for selected language
    // Format: English word → Translation
    public static String[][] getWords(String language) {
        switch (language) {
            case "Hindi":
                return new String[][]{
                        {"Hello", "नमस्ते"}, {"Thank You", "धन्यवाद"},
                        {"Good Morning", "शुभ प्रभात"}, {"Water", "पानी"},
                        {"Food", "खाना"}, {"Friend", "दोस्त"},
                        {"Love", "प्यार"}, {"Home", "घर"},
                        {"School", "स्कूल"}, {"Book", "किताब"}
                };
            case "Spanish":
                return new String[][]{
                        {"Hello", "Hola"}, {"Thank You", "Gracias"},
                        {"Good Morning", "Buenos Días"}, {"Water", "Agua"},
                        {"Food", "Comida"}, {"Friend", "Amigo"},
                        {"Love", "Amor"}, {"Home", "Casa"},
                        {"School", "Escuela"}, {"Book", "Libro"}
                };
            case "French":
                return new String[][]{
                        {"Hello", "Bonjour"}, {"Thank You", "Merci"},
                        {"Good Morning", "Bonjour"}, {"Water", "Eau"},
                        {"Food", "Nourriture"}, {"Friend", "Ami"},
                        {"Love", "Amour"}, {"Home", "Maison"},
                        {"School", "École"}, {"Book", "Livre"}
                };
            case "German":
                return new String[][]{
                        {"Hello", "Hallo"}, {"Thank You", "Danke"},
                        {"Good Morning", "Guten Morgen"}, {"Water", "Wasser"},
                        {"Food", "Essen"}, {"Friend", "Freund"},
                        {"Love", "Liebe"}, {"Home", "Zuhause"},
                        {"School", "Schule"}, {"Book", "Buch"}
                };
            case "Japanese":
                return new String[][]{
                        {"Hello", "こんにちは"}, {"Thank You", "ありがとう"},
                        {"Good Morning", "おはよう"}, {"Water", "水"},
                        {"Food", "食べ物"}, {"Friend", "友達"},
                        {"Love", "愛"}, {"Home", "家"},
                        {"School", "学校"}, {"Book", "本"}
                };
            case "Italian":
                return new String[][]{
                        {"Hello", "Ciao"}, {"Thank You", "Grazie"},
                        {"Good Morning", "Buongiorno"}, {"Water", "Acqua"},
                        {"Food", "Cibo"}, {"Friend", "Amico"},
                        {"Love", "Amore"}, {"Home", "Casa"},
                        {"School", "Scuola"}, {"Book", "Libro"}
                };
            default:
                return new String[][]{{"Hello", "Hello"}};
        }
    }

    // Returns locale code for Text-to-Speech pronunciation
    public static String getLocale(String language) {
        switch (language) {
            case "Hindi":    return "hi";
            case "Spanish":  return "es";
            case "French":   return "fr";
            case "German":   return "de";
            case "Japanese": return "ja";
            case "Italian":  return "it";
            default:         return "en";
        }
    }
}