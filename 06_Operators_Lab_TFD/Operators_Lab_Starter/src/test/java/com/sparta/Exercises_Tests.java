package com.sparta;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.fail;

public class Exercises_Tests {
	// write unit test(s) for myMethod here

    @Test
    @DisplayName("Given same number inputted for num1 and num1, return false")
    public void givenSameNumberInputtedForNum1AndNum2ReturnFalse(){
        Assertions.assertFalse(Exercises.myMethod(3,3));
    }

    @Test
    @DisplayName("Given inputted 4 and 2, return true")
    public void givenInputed4and2ReturnTrue(){
        Assertions.assertTrue(Exercises.myMethod(4,2));
    }

    @Test
    @DisplayName("Given input a num1 that is not divisible by num2, program crashes")
    public void givenInputNum1NotDivisibeByNum2CatchError(){
            Assertions.assertThrows(ArithmeticException.class, () -> {
                Exercises.myMethod(10, 0);
        });
    }


   
   @ParameterizedTest
    @ValueSource(ints = {-2, 0, 2, 348})
    @DisplayName("Given an even number, evenOdd returns true")
    public void givenAnEvenNumber_EvenOdd_ReturnsTrue(int x)
    {
        var result = Exercises.evenOdd(x);
        Assertions.assertTrue(result);
    }


    @ParameterizedTest
    @ValueSource(ints = {-3, -1, 1, 347})
    @DisplayName("Given an odd number, evenOdd returns false")
    public void givenAnOddNumber_EvenOdd_ReturnsFalse(int x)
    {
        var result = Exercises.evenOdd(x);
        Assertions.assertFalse(result);
    }

	@ParameterizedTest
    @CsvSource( {"3, 4, 13",
                  "-3, 5, -14",
                  "0, 5, 1"})
    @DisplayName("anotherMethod should return correct result")
    public void anotherMethodTest(int x, int y, int expResult){
        var result = Exercises.anotherMethod(x, y);
        Assertions.assertEquals(expResult, result);
    }


    @ParameterizedTest
    @CsvSource( {"I would like a pony, Doesn't start with H",
            "Help, Starts with H",
            "hello, Starts with H"})
    @DisplayName("StringMethod should return correct result")
    public void stringMethodTest(String phrase, String expResult){
        var result = Exercises.stringMethod(phrase);
        Assertions.assertEquals(expResult, result);
    }

    @Test
    @DisplayName("StringMethod should always return correct result")
    public void stringMethodTest(){
        var result = Exercises.stringMethod(null);
        Assertions.assertEquals("Doesn't start with H", result);
    }
}
