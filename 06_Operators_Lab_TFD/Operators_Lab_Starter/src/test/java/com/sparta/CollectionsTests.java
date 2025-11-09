package com.sparta;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CollectionsTests {

    @Test
    @DisplayName("given an integer, return a hashSet of all the integers between 1 and max inclusive that are divisible by 5")
    public void givenANIntegerMaxReturnHashSetWithAllIntsBetwwen1AndMaxInclusive(){
        HashSet res = new HashSet<>();
        res.add(5);
        res.add(10);
        res.add(15);
        res.add(20);

        Assertions.assertEquals(res,Collections.makeFiveSet(20));
    }
    @Test
    @DisplayName("test with max less than 5 ")
    void testMakeFiveSetWithMaxLessThan5() {
        HashSet<Integer> expected = new HashSet<>();

        HashSet<Integer> result = Collections.makeFiveSet(4);
        assertEquals(expected, result);
    }
    @Test
    @DisplayName("test with max 0 ")
    void testMakeFiveSetWithMax0() {
        assertThrows(IllegalArgumentException.class, () -> {
            Collections.makeFiveSet(0);
        });
    }
    @Test
    @DisplayName("test with max as negative numbers ")
    void testMakeFiveSetWithNegativeMax() {
        assertThrows(IllegalArgumentException.class, () -> {
            Collections.makeFiveSet(-5);
        });
    }


    @Test
    @DisplayName("Test with normal sentence containing various word lengths")
    void testLongWordListWithMixedLengths() {
        String sentence = "The quick brown fox jumps over the lazy dog";
        List<String> result = Collections.longWordList(sentence);

        List<String> expected = Arrays.asList("quick", "brown", "jumps");
        assertEquals(expected, result);
    }

    @Test
    @DisplayName("Test with all long words")
    void testLongWordListWithAllLongWords() {
        String sentence = "elephant giraffe monkey tiger lion";
        List<String> result = Collections.longWordList(sentence);

        List<String> expected = Arrays.asList("elephant", "giraffe", "monkey", "tiger");
        assertEquals(expected, result);
    }

    @Test
    @DisplayName("Test with all short words")
    void testLongWordListWithAllShortWords() {
        String sentence = "a an the cat dog run";
        List<String> result = Collections.longWordList(sentence);

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Test with duplicate long words")
    void testLongWordListWithDuplicates() {
        String sentence = "hello world hello universe world";
        List<String> result = Collections.longWordList(sentence);

        List<String> expected = Arrays.asList("hello", "world", "hello", "universe", "world");
        assertEquals(expected, result);
    }

    @Test
    @DisplayName("Test with exact 5-letter words")
    void testLongWordListWithExactFiveLetters() {
        String sentence = "apple house train water";
        List<String> result = Collections.longWordList(sentence);

        List<String> expected = Arrays.asList("apple", "house", "train", "water");
        assertEquals(expected, result);
    }

    @Test
    @DisplayName("Test with empty sentence")
    void testLongWordListWithEmptySentence() {
        String sentence = "";
        List<String> result = Collections.longWordList(sentence);

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Test with only whitespace")
    void testLongWordListWithWhitespace() {
        String sentence = "   \t\n  ";
        List<String> result = Collections.longWordList(sentence);

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Test with null input")
    void testLongWordListWithNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            Collections.longWordList(null);
        });
    }

}
