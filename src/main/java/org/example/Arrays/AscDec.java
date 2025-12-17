package org.example.Arrays;

public class AscDec {
    public static void main(String[] args) {


        int[] array = {2, 34, 45};

        boolean isAscending = true;
        boolean isDescending = true;

        for (int i = 0; i < array.length-1; i++) {

            if (array[i] > array[i + 1]) {
                isAscending = false;
            }

            if (array[i] < array[i + 1]) {
                isDescending = false;
            }
        }

        if (isAscending) {
            System.out.println("Ascending order");
        } else if (isDescending) {
            System.out.println("Descending order");
        } else {
            System.out.println("Not sorted");
        }

    }
}
