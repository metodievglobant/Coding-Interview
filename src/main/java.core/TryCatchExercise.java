public class TryCatchExercise {


//to run the Task do the following 
// cd workspaces/Coding-Interview/src/main/java.core
//javac TryCatchExercise.java 
// java TryCatchExercise
    public static void main(String[] args) {
        // System.out.println("Task 1 result: " + divideNumbers(10, 0));
        // System.out.println("Task 2 result: " + parseNumber("123a"));
        // System.out.println("Task 3 result: " + getArrayElement());
        // System.out.println("Task 4 result: " + getStringLength(null));

        System.out.println("End...");
        readFile("test.txt");
    }

    /*
     TASK 1
     ------
     Implement try-catch to handle division by zero.

     Requirements:
     - Try to divide a by b.
     - If ArithmeticException happens, catch it and print:
       "Cannot divide by zero".
     - Return -1 if exception occurs.
    */
    public static int divideNumbers(int a, int b) {
        // TODO: add try-catch here
        return a / b;
    }

    /*
     TASK 2
     ------
     Convert a string to integer.

     Requirements:
     - Use Integer.parseInt().
     - If NumberFormatException occurs, catch it.
     - Print "Invalid number format".
     - Return -1 if parsing fails.
    */
    public static int parseNumber(String value) {
        // TODO: add try-catch here
        return Integer.parseInt(value);
    }

    /*
     TASK 3
     ------
     Access an element from an array.

     Requirements:
     - Create an array with 3 integers.
     - Try to access index 5.
     - Catch ArrayIndexOutOfBoundsException.
     - Print "Invalid array index".
     - Return -1 if exception happens.
    */
    public static int getArrayElement() {
        int[] numbers = {1, 2, 3};

        // TODO: add try-catch here
        return numbers[5];
    }

    /*
     TASK 4
     ------
     Return the length of a string.

     Requirements:
     - Call str.length().
     - Catch NullPointerException.
     - Print "String is null".
     - Return -1 if string is null.
    */
    public static int getStringLength(String str) {
        // TODO: add try-catch here
        return str.length();
    }

    /*
     TASK 5
     ------
     Read a file.

     Requirements:
     - Use java.io.BufferedReader and FileReader.
     - Catch IOException.
     - Print "Error reading file".
     - Close the reader in a finally block (or use try-with-resources if preferred).
    */
    public static void readFile(String path) {
        // TODO: implement try-catch for reading file
    }
}