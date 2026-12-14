public class sorting {
    //  merge sort implementation in java
// public class MergeSort {

//     // Divide the array
//     public static void mergeSort(int[] arr, int si, int ei) {

//         // Base case
//         if (si >= ei) {
//             return;
//         }

//         int mid = si + (ei - si) / 2;

//         // Sort left half
//         mergeSort(arr, si, mid);

//         // Sort right half
//         mergeSort(arr, mid + 1, ei);

//         // Merge both sorted halves
//         merge(arr, si, mid, ei);
//     }

//     // Merge two sorted halves
//     public static void merge(int[] arr, int si, int mid, int ei) {

//         int[] temp = new int[ei - si + 1];

//         int i = si;      // Left half pointer
//         int j = mid + 1; // Right half pointer
//         int k = 0;        // Temporary array pointer

//         // Compare elements from both halves
//         while (i <= mid && j <= ei) {

//             if (arr[i] <= arr[j]) {
//                 temp[k] = arr[i];
//                 i++;
//             } else {
//                 temp[k] = arr[j];
//                 j++;
//             }

//             k++;
//         }

//         // Copy remaining left elements
//         while (i <= mid) {
//             temp[k++] = arr[i++];
//         }

//         // Copy remaining right elements
//         while (j <= ei) {
//             temp[k++] = arr[j++];
//         }

//         // Copy temporary array back
//         for (i = 0; i < temp.length; i++) {
//             arr[si + i] = temp[i];
//         }
//     }

//     public static void main(String[] args) {

//         int[] arr = {6, 3, 9, 5, 2, 8};

//         mergeSort(arr, 0, arr.length - 1);

//         System.out.println("Sorted Array:");

//         for (int x : arr) {
//             System.out.print(x + " ");
//         }
//     }
// }


// quick sort implementation in java

// public class QuickSort {

//     // Quick Sort method
//     public static void quickSort(int[] arr, int low, int high) {

//         if (low < high) {

//             int pivotIndex = partition(arr, low, high);

//             quickSort(arr, low, pivotIndex - 1);

//             quickSort(arr, pivotIndex + 1, high);
//         }
//     }

//     // Partition method
//     public static int partition(int[] arr, int low, int high) {

//         int pivot = arr[high];
//         int i = low - 1;

//         for (int j = low; j <= high - 1; j++) {

//             if (arr[j] < pivot) {

//                 i++;

//                 int temp = arr[i];
//                 arr[i] = arr[j];
//                 arr[j] = temp;
//             }
//         }

//         i++;

//         int temp = arr[i];
//         arr[i] = arr[high];
//         arr[high] = temp;

//         return i;
//     }

//     // Main method
//     public static void main(String[] args) {

//         int[] arr = {6, 3, 9, 5, 2, 8};

//         quickSort(arr, 0, arr.length - 1);

//         for (int x : arr) {
//             System.out.print(x + " ");
//         }
//     }
// }


//  if take first element as pivot then the code will be like this

// public static int partition(int[] arr, int low, int high) {

//     int pivot = arr[low];
//     int i = high + 1;

//     for (int j = high; j > low; j--) {

//         if (arr[j] >= pivot) {

//             i--;

//             int temp = arr[i];
//             arr[i] = arr[j];
//             arr[j] = temp;
//         }
//     }

//     int temp = arr[i - 1];
//     arr[i - 1] = arr[low];
//     arr[low] = temp;

//     return i - 1;
// }
}