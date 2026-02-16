public class ArrayTasks {

    public static void main(String[] args) {

        // Missing Number
        int list1[] = {1, 2, 3, 5};
        int size = list1.length + 1;
        int total = (size * (size + 1)) / 2;
        int sumOfElements = 0;

        for (int value : list1) {
            sumOfElements += value;
        }

        int missing = total - sumOfElements;
        System.out.println("Missing number = " + missing);


        // Maximum and Minimum
        int list2[] = {5, 2, 9, 1, 7};
        int maximum = list2[0];
        int minimum = list2[0];

        for (int num : list2) {
            if (num > maximum) {
                maximum = num;
            }
            if (num < minimum) {
                minimum = num;
            }
        }

        System.out.println("Largest = " + maximum);
        System.out.println("Smallest = " + minimum);


        // Reverse Array
        int list3[] = {1, 2, 3, 4, 5};
        System.out.print("Reverse array = ");
        for (int i = list3.length - 1; i >= 0; i--) {
            System.out.print(list3[i] + " ");
        }
        System.out.println();


        // Find Duplicate
        int list4[] = {1, 2, 3, 2, 4};
        System.out.print("Duplicate element = ");
        for (int i = 0; i < list4.length - 1; i++) {
            for (int j = i + 1; j < list4.length; j++) {
                if (list4[i] == list4[j]) {
                    System.out.print(list4[i] + " ");
                }
            }
        }
        System.out.println();


        // Palindrome Check
        int list5[] = {1, 2, 3, 2, 1};
        boolean check = true;

        int left = 0;
        int right = list5.length - 1;

        while (left < right) {
            if (list5[left] != list5[right]) {
                check = false;
                break;
            }
            left++;
            right--;
        }

        System.out.println("Palindrome array = " + check);


        // Move Zeros
        int list6[] = {1, 0, 2, 0, 3, 4};
        int count = 0;

        for (int value : list6) {
            if (value != 0) {
                list6[count] = value;
                count++;
            }
        }

        for (int i = count; i < list6.length; i++) {
            list6[i] = 0;
        }

        System.out.print("Zeros moved = ");
        for (int value : list6) {
            System.out.print(value + " ");
        }
        System.out.println();


        // Kth Largest Element
        int list7[] = {7, 2, 9, 4, 1};
        int position = 2;

        // Simple sorting
        for (int i = 0; i < list7.length - 1; i++) {
            for (int j = i + 1; j < list7.length; j++) {
                if (list7[i] > list7[j]) {
                    int temp = list7[i];
                    list7[i] = list7[j];
                    list7[j] = temp;
                }
            }
        }

        System.out.println("Kth largest = " + list7[list7.length - position]);
    }
}
