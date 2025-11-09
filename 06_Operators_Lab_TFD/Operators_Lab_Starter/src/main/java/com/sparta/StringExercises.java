package com.sparta;

import java.lang.reflect.Array;

public class StringExercises {

    public static int countWords(String[] words, String c){
        int count = 0;
        if (words == null || c == null) {
            throw new IllegalArgumentException("Parameters must not be null");
        }

        if (words.length == 0){
            throw new IllegalArgumentException("Array must not be empty");
        }

        if (c.length() != 1) {
            throw new IllegalArgumentException("Second parameter must be a single character");
        }


        for(String b : words){
            if (b.toLowerCase().startsWith(c.toLowerCase())){
                count ++;
            }
        }
        return count;


    }

    public static int countWordsInString(String sentence, String c){
        int count = 0;
        if (sentence == null || c == null){
            throw new IllegalArgumentException("Parameters  must be not null");
        }

        if (c.length() != 1) {
            throw new IllegalArgumentException("Second parameter must be a single character");
        }
        sentence = sentence.toLowerCase();
        c = c.toLowerCase();
        String[] sentenceArr = sentence.split("\\s+");
        for (String word : sentenceArr){
            if(!word.isEmpty() && word.startsWith(c)){
                count ++;
            }
        }
        return count;
    }

    public static String concatenantWordAndInt(String word, int number){
        if(word == null ){
            throw new IllegalArgumentException("word  must be not null");
        }
        if(number < 0){
            throw new IllegalArgumentException("number must be 0 or above");
        }

        word = word.replaceAll("\\s+", "").toUpperCase();
        StringBuilder numberString = new StringBuilder();
        for (int i = 0; i < number; i++){
            numberString.append(Integer.toString(i));
        }
        word = word +numberString;
        return word;

    }

    public static boolean palindrome (String word){
        if (word.isEmpty()){
            return false;
        }
        word =word.toLowerCase();
        String r ="";
        for(int i = 0; i < word.length(); i++){
            r = word.charAt(i) + r;
        }

        if (r.equals(word)){
            return true;
        }else{
            return false;
        }
    }



}

