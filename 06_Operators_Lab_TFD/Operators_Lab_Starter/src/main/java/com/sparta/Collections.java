package com.sparta;

import java.util.*;

public class Collections {

    public static HashSet<Integer> makeFiveSet(int max){

        if(max < 1 ){
            throw new IllegalArgumentException("number can not be less than 1");
        }
        HashSet res = new HashSet();

        for (int i = 1; i <= max; i++){
            if(i % 5 == 0){
                res.add(i);
            }
        }
        return res;

    }

    public static List<String> longWordList(String sentence){

        if (sentence == null ){
            throw new IllegalArgumentException("string can not be null");
        }
        ArrayList res = new ArrayList<>();

        if(sentence.isEmpty()){
            return res;
        }
        sentence = sentence.trim();
        String[] words  = sentence.split("\\s+");

        for (String word : words){
            if(word.length() >= 5){
                res.add(word);
            }
        }
        return res;

    }
}
