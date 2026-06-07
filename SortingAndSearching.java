public class SortingAndSearching {

    // Bubble Sort: Repeatedly steps through the list, compares adjacent elements and swaps them if they are in the wrong order
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break; // Optimization: If no two elements were swapped, array is sorted
        }
    }

    // Insertion Sort: Builds the final sorted array one item at a time
    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;

            // Move elements of arr[0..i-1], that are greater than key, to one position ahead
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }

    // Merge Sort: Divide and conquer algorithm
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; ++i) L[i] = arr[left + i];
        for (int j = 0; j < n2; ++j) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    // Binary Search: Requires a sorted array. Divides search interval in half.
    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) return mid;
            if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1; // Not found
    }

    public static void printArray(int[] arr) {
        for (int num : arr) System.out.print(num + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr1 = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Original array: ");
        printArray(arr1);
        bubbleSort(arr1);
        System.out.println("After Bubble Sort: ");
        printArray(arr1);

        int[] arr2 = {12, 11, 13, 5, 6};
        System.out.println("\nOriginal array: ");
        printArray(arr2);
        insertionSort(arr2);
        System.out.println("After Insertion Sort: ");
        printArray(arr2);

        int[] arr3 = {38, 27, 43, 3, 9, 82, 10};
        System.out.println("\nOriginal array: ");
        printArray(arr3);
        mergeSort(arr3, 0, arr3.length - 1);
        System.out.println("After Merge Sort: ");
        printArray(arr3);

        int target = 43;
        int index = binarySearch(arr3, target);
        System.out.println("\nBinary Search for " + target + " in merged array: " + (index != -1 ? "Found at index " + index : "Not found"));
    }
}
