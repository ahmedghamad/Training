package com.sparta;

public class Exercises {

    // Question 1 change this method so that it uses the ternary operator ?
    public static String getForecast(int temp) {
        return (temp < 15)? "It's cold" : "It's hot";
    }

    // Question 2
    // returns the average of the array nums
    public static double average(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        if (nums.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }

        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        return (double) sum / nums.length;
    }

    // Question 3

    // returns the type of ticket a customer is eligible for based on their age
    // "Standard" if they are between 18 and 59 inclusive
    // "OAP" if they are 60 or over
    // "Student" if they are 13-17 inclusive
    // "Child" if they are 5-12
    // "Free" if they are under 5
    public static String ticketType(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative: " + age);
        }
        if (age > 120) {
            throw new IllegalArgumentException("Age appears to be invalid: " + age);
        }

        if (age >= 18 && age <= 59) {
            return "Standard";
        } else if (age >= 60) {
            return "OAP";
        } else if (age >= 13) {
            return "Student";
        } else if (age >= 5) {
            return "Child";
        } else {
            return "Free";
        }
    }

    // Question 4
    public static String grade(int mark)
    {
        if (mark < 0) {
            throw new IllegalArgumentException("Mark cannot be negative: " + mark);
        }
        if (mark > 100) {
            throw new IllegalArgumentException("Mark cannot exceed 100: " + mark);
        }
        if (mark <= 39){
            return "Fail";
        }else{
            if (mark >= 75 && mark <=100){
                return "Pass with Distinction";
            } else if (mark >= 60) {
                return "Pass with Merit";
            } else {
                return "Pass";
            }
        }

    }

    // Question 5
    public static int getScottishMaxWeddingNumber(int covidLevel)
    {
        switch (covidLevel) {
            case 1:
                return 100;
            case 2:
            case 3:
                return 50;
            case 4:
                return 20;
            default:
                return 200;
        }
    }
}
