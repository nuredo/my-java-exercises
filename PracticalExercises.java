/**
 * Practical Exercises - Array Statistics, Methods, and Classes
 * These exercises cover arrays, methods, overloading, recursion, and OOP concepts
 */

public class PracticalExercises {

    // ==================== EXERCISE 1: Array Statistics ====================
    /**
     * Exercise 1: Array Statistics
     * Declare an int array of 6 student marks. Write methods to return the 
     * highest, lowest, and average mark.
     */
    
    public static int findHighest(int[] marks) {
        int highest = marks[0];
        for (int mark : marks) {
            if (mark > highest) {
                highest = mark;
            }
        }
        return highest;
    }
    
    public static int findLowest(int[] marks) {
        int lowest = marks[0];
        for (int mark : marks) {
            if (mark < lowest) {
                lowest = mark;
            }
        }
        return lowest;
    }
    
    public static double calculateAverage(int[] marks) {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return (double) sum / marks.length;
    }
    
    // ==================== EXERCISE 2: Reverse an Array ====================
    /**
     * Exercise 2: Reverse an Array
     * Write a method reverseArray(int[] arr) that returns a new array 
     * with elements in reverse order.
     */
    
    public static int[] reverseArray(int[] arr) {
        int[] reversed = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            reversed[i] = arr[arr.length - 1 - i];
        }
        return reversed;
    }
    
    // ==================== EXERCISE 3: Temperature Converter ====================
    /**
     * Exercise 3: Temperature Converter
     * Write overloaded methods: celsiusToFahrenheit(double c) and 
     * fahrenheitToCelsius(double f). Call each from main().
     */
    
    // Overloaded method 1: Celsius to Fahrenheit
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9/5) + 32;
    }
    
    // Overloaded method 2: Fahrenheit to Celsius
    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5/9;
    }
    
    // ==================== EXERCISE 4: Recursive Power ====================
    /**
     * Exercise 4: Recursive Power
     * Implement power(int base, int exp) recursively with exp==0 as the base case.
     * Compare with Math.pow().
     */
    
    public static long power(int base, int exp) {
        // Base case: any number to the power of 0 is 1
        if (exp == 0) {
            return 1;
        }
        // Recursive case: base * power(base, exp-1)
        return base * power(base, exp - 1);
    }
    
    // ==================== EXERCISE 5: Grade Book Class ====================
    /**
     * Exercise 5: Grade Book Class
     * Build a GradeBook class that stores marks in an array with methods:
     * addGrade(), average(), highest(), lowest(), printReport()
     */
    
    public static class GradeBook {
        private int[] grades;
        private int count;
        
        // Constructor
        public GradeBook(int capacity) {
            grades = new int[capacity];
            count = 0;
        }
        
        // Add a grade to the gradebook
        public void addGrade(int grade) {
            if (count < grades.length) {
                grades[count] = grade;
                count++;
            } else {
                System.out.println("GradeBook is full! Cannot add more grades.");
            }
        }
        
        // Calculate average of all grades
        public double average() {
            if (count == 0) {
                return 0;
            }
            int sum = 0;
            for (int i = 0; i < count; i++) {
                sum += grades[i];
            }
            return (double) sum / count;
        }
        
        // Find the highest grade
        public int highest() {
            if (count == 0) {
                return -1; // Return -1 if no grades
            }
            int max = grades[0];
            for (int i = 0; i < count; i++) {
                if (grades[i] > max) {
                    max = grades[i];
                }
            }
            return max;
        }
        
        // Find the lowest grade
        public int lowest() {
            if (count == 0) {
                return -1; // Return -1 if no grades
            }
            int min = grades[0];
            for (int i = 0; i < count; i++) {
                if (grades[i] < min) {
                    min = grades[i];
                }
            }
            return min;
        }
        
        // Print a detailed report
        public void printReport() {
            System.out.println("\n========== GRADE BOOK REPORT ==========");
            System.out.println("Total Grades Recorded: " + count);
            System.out.println("Average: " + String.format("%.2f", average()));
            System.out.println("Highest Grade: " + highest());
            System.out.println("Lowest Grade: " + lowest());
            System.out.print("All Grades: ");
            for (int i = 0; i < count; i++) {
                System.out.print(grades[i]);
                if (i < count - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("\n=====================================\n");
        }
    }
    
    // ==================== MAIN METHOD ====================
    /**
     * Main method to test all exercises
     */
    public static void main(String[] args) {
        System.out.println("========== PRACTICAL EXERCISES ==========\n");
        
        // Exercise 1: Array Statistics
        System.out.println("--- EXERCISE 1: Array Statistics ---");
        int[] studentMarks = {85, 92, 78, 95, 88, 81};
        System.out.println("Student Marks: " + java.util.Arrays.toString(studentMarks));
        System.out.println("Highest Mark: " + findHighest(studentMarks));
        System.out.println("Lowest Mark: " + findLowest(studentMarks));
        System.out.println("Average Mark: " + String.format("%.2f", calculateAverage(studentMarks)));
        
        // Exercise 2: Reverse an Array
        System.out.println("\n--- EXERCISE 2: Reverse an Array ---");
        int[] originalArray = {1, 2, 3, 4, 5};
        int[] reversedArray = reverseArray(originalArray);
        System.out.println("Original Array: " + java.util.Arrays.toString(originalArray));
        System.out.println("Reversed Array: " + java.util.Arrays.toString(reversedArray));
        
        // Exercise 3: Temperature Converter
        System.out.println("\n--- EXERCISE 3: Temperature Converter ---");
        double celsius = 25;
        double fahrenheit = 77;
        System.out.println(celsius + "°C = " + String.format("%.2f", celsiusToFahrenheit(celsius)) + "°F");
        System.out.println(fahrenheit + "°F = " + String.format("%.2f", fahrenheitToCelsius(fahrenheit)) + "°C");
        
        // Exercise 4: Recursive Power
        System.out.println("\n--- EXERCISE 4: Recursive Power ---");
        int base = 2;
        int exponent = 10;
        long recursiveResult = power(base, exponent);
        double mathPowResult = Math.pow(base, exponent);
        System.out.println("Recursive power(" + base + ", " + exponent + ") = " + recursiveResult);
        System.out.println("Math.pow(" + base + ", " + exponent + ") = " + (long)mathPowResult);
        System.out.println("Results Match: " + (recursiveResult == (long)mathPowResult));
        
        // Exercise 5: Grade Book Class
        System.out.println("\n--- EXERCISE 5: Grade Book Class ---");
        GradeBook myGradeBook = new GradeBook(10);
        myGradeBook.addGrade(95);
        myGradeBook.addGrade(87);
        myGradeBook.addGrade(92);
        myGradeBook.addGrade(78);
        myGradeBook.addGrade(88);
        myGradeBook.addGrade(91);
        
        myGradeBook.printReport();
        
        System.out.println("========== END OF EXERCISES ==========");
    }
}
