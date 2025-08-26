import java.util.Arrays;
import java.util.Stack;

public class DSA_Array {

    public static void main(String[] args) {
        int[] intArray0 = {-11, 2, 1, 2, 0, -7, 3, 3, -5};
        int[] intArray1 = {2, 2, 1, 2, 0, -7, -4, -2, -4};
        int[] intArray2 = {};
        int[] intArray3 = {1, 2, 7, -22, 0, -7, -4, 3, -5};
        //bubbleSort(intArray);
        //selectionSort(intArray);
        //insertionSort(intArray);
        //displayArray(intArray);
        //System.out.println(checkPalindromeArray(intArray));
        //System.out.println(revertString("HelloWorld!"));
        //System.out.println(checkAnagram("aaargerga", "aaaa"));
        //System.out.println(checkAnagram("aaabb", "babaa"));
        //System.out.println(checkAnagram("123bn", "nb123"));
        /*int[] resultArray = search(intArray, 2);
        for (int item: resultArray) {
            System.out.print(item + " ");
        }*/
        System.out.println(searchMostFrequentElement2(intArray0));
        System.out.println(searchMostFrequentElement2(intArray1));
        //System.out.println(searchMostFrequentElement(intArray2));
        System.out.println(searchMostFrequentElement2(intArray3));


    }

    // Search most frequent element in Array
    // use nested loop
    public static int searchMostFrequentElement1(int[] integerArray) {
        if (integerArray.length == 0) {
            throw new RuntimeException("Array is empty");
        }
        int max = 0;
        // this variable save
        int element = integerArray[0];
        for (int i = 0; i < integerArray.length; i++) {
            int count = 0;
            for (int j = 0; j < integerArray.length; j++) {
                if (integerArray[i] == integerArray[j]) {
                    count++;
                }
            }
            if (count > max || count == max && integerArray[i] > element) {
                max = count;
                element = integerArray[i];
            }
        }
        return element;
    }

    public static int searchMostFrequentElement2(int[] integerArray) {
        if (integerArray.length == 0) {
            return 0;
        }

        Arrays.sort(integerArray);

        int resultElement = integerArray[0];
        int maxCount = 0;
        int count = 1;

        for (int index = 1; index < integerArray.length; index++) {
            if (integerArray[index] == integerArray[index - 1]) {
                count++;
            } else {
                count = 1;
            }

            if (count > maxCount || count == maxCount && integerArray[index] > resultElement) {
                maxCount = count;
                resultElement = integerArray[index];
            }
        }
        return resultElement;
    }

    public static void displayArray(int[] intArray) {
        for (int value: intArray) {
            System.out.print(value + " ");
        }
    }

    public static void bubbleSort(int[] intArray) {
        for (int i = 0; i < intArray.length - 1; i++) {
            boolean changed = false;
            for (int j = 0; j < intArray.length - i - 1; j++) {
                if (intArray[j] > intArray[j + 1]) {
                    int temp = intArray[j];
                    intArray[j] = intArray[j + 1];
                    intArray[j + 1] = temp;
                    changed = true;
                }
            }
            if (!changed) {
                break;
            }
        }
    }

    public static void selectionSort(int[] intArray) {
        for (int i = 0; i < intArray.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < intArray.length; j++) {
                if (intArray[j] < intArray[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = intArray[i];
            intArray[i] = intArray[minIndex];
            intArray[minIndex] = temp;
        }
    }

    public static void insertionSort(int[] intArray) {
        for (int i = 1; i < intArray.length; i++) {
            int newValue = intArray[i];
            int j = i - 1;
            while (j >= 0 && intArray[j] > newValue) {
                intArray[j + 1] = intArray[j];
                j--;
            }
            intArray[j + 1] = newValue;
        }

    }

    public static boolean checkPalindromeArray(int[] intArray) {
        if (intArray.length <= 1) {
            return true;
        }

        for (int index = 0; index < (intArray.length / 2); index++) {
            if (intArray[index] != intArray[intArray.length - 1 - index]) {
                return false;
            }
        }
        return true;
    }

    public static String revertString(String stringInput) {
        String revertedString = new StringBuilder(stringInput).reverse().toString();
        return revertedString;
    }

    public static boolean checkPalindromeString(String stringInput) {
        for (int index = 0; index < stringInput.length() / 2; index++) {
            if (stringInput.charAt(index) != stringInput.charAt(stringInput.length() - 1 - index)) {
                return false;
            }
        }
        return true;
    }

    public static boolean checkAnagram(String firstString, String secondString) {
        if (firstString.length() != secondString.length()) {
            return false;
        }
        char[] str1 = firstString.toCharArray();
        char[] str2 = secondString.toCharArray();
        Arrays.sort(str1);
        Arrays.sort(str2);
        for (int index = 0; index < str1.length; index++) {
            if (str1[index] != str2[index]) {
                return false;
            }
        }
        return true;
    }

    // Tim 2 so co tong = target
    public static int[] search(int[] intArray, int target) {
        for (int i = 0; i < intArray.length - 1; i++) {
            for (int j = i + 1; j < intArray.length; j++) {
                if (intArray[i] + intArray[j] == target) {
                    int[] resultArray = new int[2];
                    resultArray[0] = intArray[i];
                    resultArray[1] = intArray[j];
                    return resultArray;
                }
            }
        }
        return new int[0];

    }

    public static void sortForObjetct(Integer[] objects) {
        Arrays.sort(objects);
    }
}