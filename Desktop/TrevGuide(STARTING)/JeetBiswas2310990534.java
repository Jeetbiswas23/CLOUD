import java.util.*;
public class JeetBiswas2310990534 {
    public static int findTarget(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1; 
    }

    public static boolean doesNumberExist(int[] arr, int target) {
        for (int num : arr) {
            if (num == target) {
                return true;
            }
        }
        return false;
    }

    public static int findMaximum(int[] arr) {
        int max = arr[0];
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    public static int findMinimum(int[] arr) {
        int min = arr[0];
        for (int num : arr) {
            if (num < min) {
                min = num;
            }
        }
        return min;
    }

    public static int findFirstOccurrence(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i; 
            }
        }
        return -1; 
    }

    public static int countOccurrences(int[] arr, int target) {
        int count = 0;
        for (int num : arr) {
            if (num == target) {
                count++; 
            }
        }
        return count;
    }

    public static int sumGreaterThanTarget(int[] arr, int target) {
        int sum = 0;
        for (int num : arr) {
            if (num > target) {
                sum += num;
            }
        }
        return sum;
    }

    public static int findSecondLargest(int[] arr) {
        if (arr.length < 2) {
            return -1; 
        }
        int largest = arr[0];
        int secondLar = Integer.MIN_VALUE;
        
        for (int num : arr) {
            if (num > largest) {
                secondLar = largest;
                largest = num;
            } else if (num > secondLar && num != largest) {
                secondLar = num;
            }
        }
        
        return secondLar;
    }

    public static double findAverage(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return (double) sum / arr.length;
    }

    public static int[] findElementsgreaterthanaverage(int[] arr) {
        double average = findAverage(arr);
        int count = 0;
        for (int num : arr) {
            if (num > average) {
                count++;
            }
        }
        int[] result = new int[count];
        int index = 0;
    
        for (int num : arr) {
            if (num > average) {
                result[index++] = num;
            }
        }
        return result;
    }

    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {12, 0, 3, 15, 6};
        System.out.println("Minimum element: " + findMinimum(arr));
        
        int[] arr2 = {1, 2, 2, 3, 4, 2, 5};
        int target = 2;
        
        System.out.println("Index: " + findTarget(arr2, target));
        System.out.println("Exists: " + doesNumberExist(arr2, target));
        System.out.println("Maximum: " + findMaximum(arr2));
        System.out.println("First occurrence: " + findFirstOccurrence(arr2, target));
        System.out.println("Count of occurrences: " + countOccurrences(arr2, target));
        
        int[] arr3 = {1, 5, 10, 15, 20};
        int targetSum = 12;
        System.out.println("Sum of elements greater than " + targetSum + ": " + sumGreaterThanTarget(arr3, targetSum));

        int[] arr4 = {12, 35, 1, 10, 34, 1};
        System.out.println("Second largest element: " + findSecondLargest(arr4));
        
        int[] arr5 = {1, 2, 3, 4, 5};
        System.out.println("Average: " + findAverage(arr5));
        System.out.print("Elements greater than average: ");
        printArray(findElementsgreaterthanaverage(arr5));
    }
}
