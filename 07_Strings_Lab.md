<img src="https://boolerang.co.uk/wp-content/uploads/job-manager-uploads/company_logo/2018/04/SG-Logo-Black.png" alt="Sparta Logo" width="200"/>

---

# Lab - Strings

## Setup 
Do this lab in the same project as the lesson.

Add a new Java class called `StringExercises` to the same package as the code-along code.

Add a new package to the `test` folder with the same name as the package in your `main` folder.

Add to it a new Java class called `StringExercisesTests`

Make sure that your `pom` file includes the `junit` dependency (the version may be later than the one shown)

```bash
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.8.1</version>
</dependency>
```

### Question 1
**Count words which start with...**

Create and test a method `countWords` which:
- has two parameters:  
  - an array of Strings
  - a character
- returns an integer - the number of strings in the array that start with the given character (regardless of case)

For example, given the array
```java
String[] words = {"The", "cat", "in", "the", "hat"};
```

`countWords(words, 't')`  would return `2`;

### Question 2
**Count words in a string**

Create and test a method `countWordsInString` which  
- has two parameters:  
  - a single `String`
  - a character
- returns an integer - the number of words in the string that start with the given character (regardless of case)

For example, given the string
```java
String phrase = "The cat in the hat";
```

`countWordsInString(phrase, 't') would return `2`;

NOTE You don't need to repeat code you've already written!  `countWordsInString` should call the `countWords` method you made earlier.

### Question 3
**String transformations**

Write unit tests for a method which makes the following transformations:

   Input string  |Input int | Output String
   --------------|----------|--------------
   "  Cathy"     |   10     | "CATHY0123456789"
   ""            |    4     | "0123"
   " Piano  "    |   12     | "PIANO01234567891011"

   Now write a method to pass the tests.

### Question 4

**Palindrome**

A palindrome is a string that reads the same both forwards and backwards. For example, 'civic' or 'madam'.

Write a Java application that takes a string as an argument and returns `true` if the string is a palindrome, and `false` if it isn't.

NOTE: Consideration should be given to upper and lower case characters.

Error checking should also take place to ensure that a zero length string returns false.
