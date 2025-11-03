import java.util.Arrays;

/**
 * This program works with an int array to find the count, sum, average, 
 * maximum value, and the index of the maximum number.
 * 
 * @author Wanhong He
 * @version 1.0
 * @since 11/2/2025
 */


public class ArrayMethods {

    /** the array used for testing */
    private int[] myArray = {7, 8, 8, 3, 4, 9, 8, 7};

    /**
     * Counts how many values are in the array.
     * @return number of elements in the array
     */
    public int count() {
        int total = 0;
        for (int num : myArray) {
            total++;
        }
        return total;
    }

    /**
     * Adds up all numbers in the array.
     * @return sum of all values
     */
    public int sum() {
        int total = 0;
        for (int num : myArray) {
            total += num;
        }
        return total;
    }

    /**
     * Finds the average value in the array.
     * @return average of all values
     */
    public double average() {
        return (double) sum() / count();
    }

    /**
     * Finds the biggest number in the array.
     * @return the maximum value
     */
    public int findMax() {
        int max = myArray[0];
        for (int num : myArray) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    /**
     * Finds where the biggest number is in the array.
     * @return the index of the largest value
     */
    public int findIndexOfMax() {
        int maxIndex = 0;
        int maxValue = myArray[0];
        for (int i = 1; i < myArray.length; i++) {
            if (myArray[i] > maxValue) {
                maxValue = myArray[i];
                maxIndex = i;
            }
        }
        return maxIndex;
    }

    /**
     * Prints an int array in a nice format.
     * @param inArray the array to print
     */
    public void print(int[] inArray) {
        System.out.print("{");
        int i;
        for (i = 0; i < inArray.length - 1; i++) {
            System.out.print(inArray[i] + ", ");
        }
        if (inArray.length > 0) {
            System.out.print(inArray[i]);
        }
        System.out.println("}");
    }
}
