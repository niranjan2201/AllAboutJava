import java.util.*;

public class Divide_Conquer {

    // // Function to print the array
    // public static void printArr(int arr[]) {
    //     for (int i = 0; i < arr.length; i++) {
    //         System.out.print(arr[i] + " ");
    //     }
    //     System.out.println();
    // }

    // // // Merge Sort function
    // // public static void mergeSort(int arr[], int si, int ei) {
    // //     if (si >= ei) {
    // //         return;
    // //     }

    // //     int mid = si + (ei - si) / 2;
    // //     mergeSort(arr, si, mid);
    // //     mergeSort(arr, mid + 1, ei);
    // //     merge(arr, si, mid, ei);
    // // }

    // // // Merge function
    // // public static void merge(int arr[], int si, int mid, int ei) {
    // //     int temp[] = new int[ei - si + 1];
    // //     int i = si;
    // //     int j = mid + 1;
    // //     int k = 0;

    // //     while (i <= mid && j <= ei) {
    // //         if (arr[i] < arr[j]) {
    // //             temp[k++] = arr[i++];
    // //         } else {
    // //             temp[k++] = arr[j++];
    // //         }
    // //     }

    // //     while (i <= mid) {
    // //         temp[k++] = arr[i++];
    // //     }
    // //     while (j <= ei) {
    // //         temp[k++] = arr[j++];
    // //     }

    // //     for (k = 0, i = si; k < temp.length; k++, i++) {
    // //         arr[i] = temp[k];
    // //     }
    // // }

    // // Quick Sort function
    // public static void quickSort(int arr[], int si, int ei) {
    //     if (si < ei) {
    //         int pidx = partition(arr, si, ei);
    //         quickSort(arr, si, pidx - 1);
    //         quickSort(arr, pidx + 1, ei);
    //     }
    // }

    // // Partition function for Quick Sort
    // public static int partition(int arr[], int si, int ei) {
    //     int pivot = arr[ei];
    //     int i = si - 1;

    //     for (int j = si; j < ei; j++) {
    //         if (arr[j] <= pivot) {
    //             i++;
    //             // Swap arr[i] and arr[j]
    //             int temp = arr[i];
    //             arr[i] = arr[j];
    //             arr[j] = temp;
    //         }
    //     }

    //     // Place the pivot element in the correct position
    //     i++;
    //     int temp = arr[i];
    //     arr[i] = arr[ei];
    //     arr[ei] = temp;

    //     return i; // Return the partition index
    // }







// Search and rotated array code
 public static int Search(int arr[], int tar, int si, int ei) {
        if (si > ei) {
            return -1; // Base case: Target not found
        }

        int mid = si + (ei - si) / 2;

        // If the mid element is the target, return its index
        if (arr[mid] == tar) {
            return mid;
        }

        // Check if the left half is sorted
        if (arr[si] <= arr[mid]) {
            // Check if the target is within the left half
            if (arr[si] <= tar && tar <= arr[mid]) {
                return Search(arr, tar, si, mid - 1);
            } else { // Otherwise, search in the right half
                return Search(arr, tar, mid + 1, ei);
            }
        } else { // Right half is sorted
            // Check if the target is within the right half
            if (arr[mid] <= tar && tar <= arr[ei]) {
                return Search(arr, tar, mid + 1, ei);
            } else { // Otherwise, search in the left half
                return Search(arr, tar, si, mid - 1);
            }
        }
    }



    public static void main(String args[]) {
        // int arr[] = {4,5,6,7,0,1,2};

        // Uncomment for Merge Sort
        // mergeSort(arr, 0, arr.length - 1);

        // Quick Sort
        // quickSort(arr, 0, arr.length - 1);
        // printArr(arr);

        int arr[] = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;

        // Search for the target in the rotated sorted array
        int tarIdx = Search(arr, target, 0, arr.length - 1);
        System.out.println("Target index: " + tarIdx);
    }
}

