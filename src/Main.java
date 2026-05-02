import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner inputScanner = new Scanner(System.in);

        //  1. AnagramChecker
        String firstWord = inputScanner.next();
        String secondWord = inputScanner.next();

        if (AnagramChecker.checkIfAnagrams(firstWord, secondWord)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

        //  2. ArrayStatistics
        int n = inputScanner.nextInt();
        int[] numbers = new int[n];

        for (int i = 0; i < n; i++) {
            numbers[i] = inputScanner.nextInt();
        }

        int k = inputScanner.nextInt();

        System.out.println(ArrayStatistics.findKthSmallest(numbers.clone(), k));
        System.out.println(ArrayStatistics.findMedianValue(numbers.clone()));

        //  3. ShippingManager
        int size = inputScanner.nextInt();
        int[] weights = new int[size];

        int maxWeight = 0;
        int totalSum = 0;

        for (int i = 0; i < size; i++) {
            weights[i] = inputScanner.nextInt();
            if (weights[i] > maxWeight) maxWeight = weights[i];
            totalSum += weights[i];
        }

        int daysLimit = inputScanner.nextInt();

        System.out.println(
                ShippingManager.findMinimumCapacity(weights, daysLimit, maxWeight, totalSum)
        );
    }
}


class AnagramChecker {

    public static boolean checkIfAnagrams(String str1, String str2) {
        if (str1.length() != str2.length()) return false;

        char[] firstArray = str1.toCharArray();
        char[] secondArray = str2.toCharArray();

        sortCharacters(firstArray, 0, firstArray.length - 1);
        sortCharacters(secondArray, 0, secondArray.length - 1);

        for (int i = 0; i < firstArray.length; i++) {
            if (firstArray[i] != secondArray[i]) return false;
        }
        return true;
    }

    public static void sortCharacters(char[] array, int low, int high) {
        if (low < high) {
            int pivotIndex = partitionChars(array, low, high);
            sortCharacters(array, low, pivotIndex - 1);
            sortCharacters(array, pivotIndex + 1, high);
        }
    }

    private static int partitionChars(char[] array, int low, int high) {
        char pivot = array[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (array[j] < pivot) {
                i++;
                char temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        char temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;

        return i + 1;
    }
}

class ArrayStatistics {

    public static int findKthSmallest(int[] numbers, int k) {
        performQuickSort(numbers, 0, numbers.length - 1);
        return numbers[k - 1];
    }

    public static int findMedianValue(int[] numbers) {
        performQuickSort(numbers, 0, numbers.length - 1);
        return numbers[numbers.length / 2];
    }

    public static void performQuickSort(int[] array, int low, int high) {
        if (low < high) {
            int pi = partitionNumbers(array, low, high);
            performQuickSort(array, low, pi - 1);
            performQuickSort(array, pi + 1, high);
        }
    }

    private static int partitionNumbers(int[] array, int low, int high) {
        int pivot = array[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (array[j] < pivot) {
                i++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        int temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;

        return i + 1;
    }
}

class ShippingManager {

    public static int findMinimumCapacity(int[] weights, int days, int low, int high) {
        int result = high;

        while (low <= high) {
            int midCapacity = low + (high - low) / 2;

            if (canShipWithCapacity(weights, days, midCapacity)) {
                result = midCapacity;
                high = midCapacity - 1;
            } else {
                low = midCapacity + 1;
            }
        }

        return result;
    }

    private static boolean canShipWithCapacity(int[] weights, int daysLimit, int capacity) {
        int currentDayCount = 1;
        int currentLoad = 0;

        for (int weight : weights) {
            if (currentLoad + weight > capacity) {
                currentDayCount++;
                currentLoad = weight;
            } else {
                currentLoad += weight;
            }
        }

        return currentDayCount <= daysLimit;
    }
}