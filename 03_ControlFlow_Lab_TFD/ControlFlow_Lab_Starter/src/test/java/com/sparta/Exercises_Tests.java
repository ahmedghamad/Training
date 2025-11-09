package com.sparta;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class Exercises_Tests {
    @Test
    @DisplayName("Given a temperature less than 15, getForecast returns It's cold")
    public void getForecast_Cold() {
        Assertions.assertEquals("It's cold", Exercises.getForecast(14) );
    }

    @Test
    @DisplayName("Given a temperature of 15, getForecast returns It's hot")
    public void getForecast_Hot() {
        Assertions.assertEquals("It's hot", Exercises.getForecast(15) );
    }

    @Test
    @DisplayName("Given a temperature over 15, getForecast returns It's hot")
    public void getForecast_Over15_Hot() {
        Assertions.assertEquals("It's hot", Exercises.getForecast(125));
    }
    @Test
    @DisplayName("Average returns correct average")
    public void Average_ReturnsCorrectAverage()
    {
        int[] nums = { 3, 8, 1, 7, 3 };
        Assertions.assertEquals(4.4, Exercises.average(nums));
    }

    @Test
    @DisplayName("Should throw exception for null array")
    void testAverageNullArray() {
        assertThrows(IllegalArgumentException.class, () -> {
            Exercises.average(null);
        });
    }

    @Test
    @DisplayName("Should throw exception for empty array")
    void testAverageEmptyArray() {
        int[] input = {};
        assertThrows(IllegalArgumentException.class, () -> {
            Exercises.average(input);
        });
    }

    @ParameterizedTest
    @CsvSource( {
            "100, OAP",
            "60, OAP",
            "59, Standard",
            "18, Standard",
            "17, Student",
            "13, Student",
            "12, Child",
            "5, Child",
            "4, Free",
            "0, Free"
    })
    @DisplayName("Testing ticket types by age")
    public void TicketTypeTest(int age, String expected)
    {
        var result = Exercises.ticketType(age);
        Assertions.assertEquals(expected, result);
    }

    @Test
    @DisplayName("Should throw exception for negative age")
    void testNegativeAge() {
        assertThrows(IllegalArgumentException.class, () -> {
            Exercises.ticketType(-1);
        });

    }

    @Test
    @DisplayName("Should throw exception for unreasonably high age")
    void testExtremeHighAge() {
        assertThrows(IllegalArgumentException.class, () -> {
            Exercises.ticketType(121);
        });


    }



    // write unit tests for the 'Grade' method here



    @ParameterizedTest
    @CsvSource( {
            "100, Pass with Distinction",
            "75, Pass with Distinction",
            "74, Pass with Merit",
            "60, Pass with Merit",
            "59, Pass",
            "40, Pass",
            "39, Fail",
            "0, Fail"
    })
    @DisplayName("Testing Grade types by mark")
    public void GardeTypeTest(int mark, String expected)
    {
        var result = Exercises.grade(mark);
        Assertions.assertEquals(expected, result);
    }

    @Test
    @DisplayName("Should throw exception for negative marks")
    void testNegativeMarks() {
        assertThrows(IllegalArgumentException.class, () -> {
            Exercises.grade(-1);
        });

    }
    @Test
    @DisplayName("Should throw exception for marks above 100")
    void testMarksAbove100() {
        assertThrows(IllegalArgumentException.class, () -> {
            Exercises.grade(101);
        });

    }



    // write unit tests for the Scottish wedding example here

    @ParameterizedTest
    @CsvSource( {
            "4, 20",
            "3, 50",
            "2, 50",
            "1, 100",
            "0, 200"
    })
    @DisplayName("Testing number of attendees according to Covid level")
    public void getattendees(int level, int expected)
    {
        int attendees = Exercises.getScottishMaxWeddingNumber(level);
        Assertions.assertEquals(expected, attendees);
    }


}
