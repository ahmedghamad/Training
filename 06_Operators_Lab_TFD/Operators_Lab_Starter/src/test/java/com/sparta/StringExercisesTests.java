package com.sparta;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class StringExercisesTests {
    @Test
    @DisplayName("Should count words in an Array that start with specified character, ignoring case")
    public void givenACharAndAnArrayOfStringsReturnTheCountOfHowManyTimesEachWordStartsWithChar(){
        String[] words = {"The", "cat", "in", "the", "hat"};
        Assertions.assertEquals(2,StringExercises.countWords(words,"t"));
    }


    @Test
    @DisplayName("Should count words in a string that start with specified character, ignoring case")
    public void givenACharAndStringReturnTheCountOfHowManyTimesEachWordStartsWithChar(){
        String sentence = "The cat in the hat";
        Assertions.assertEquals(2,StringExercises.countWordsInString(sentence,"t"));
    }

    @Test
    @DisplayName("given a string and int,should concatenate a string and integers upto the input integer.")
    public void givenAStringAndIntReturnAStringIncludingTheStringAndIntsUptoInputInt(){
        String word = " Cathy";
        int number = 10;
        Assertions.assertEquals("CATHY0123456789",StringExercises.concatenantWordAndInt(word, number));
    }

    @Test
    @DisplayName("given a string and int,should concatenate a string and integers upto the input integer.")
    public void givenAnEmptyStringAndIntReturnAStringIncludingTheStringAndIntsUptoInputInt(){
        String word = "";
        int number = 4;
        Assertions.assertEquals("0123",StringExercises.concatenantWordAndInt(word, number));
    }

    @Test
    @DisplayName("given a string, Should check if it is palindrome and return true or false")
    public void givenAStringReturnTrueOrFalseIfPalindrome(){
        String word = "civic";
        Assertions.assertTrue( StringExercises.palindrome(word));
    }


}
