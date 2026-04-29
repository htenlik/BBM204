import java.util.Arrays;
import java.lang.Math;


public class Sorting {

    private static void swap(int[] A, int i, int j) {
        int temp = A[i];
        A[i] = A[j];
        A[j] = temp;
    }


    public static void combSort(int[] A) {
        int gap = A.length;
        double shrink = 1.3;
        boolean sorted = false;

        while (!sorted) {
            gap = (int) Math.max(1, Math.floor(gap / shrink));
            sorted = (gap == 1);
            for (int i = 0; i < A.length-gap; i++) {
                if(A[i] > A[i+gap]){
                    swap(A, i, i+gap);
                    sorted = false;
                }//end if
            }//end for
        }//end while
    }//end procedure

    public static void insertionSort(int[] A){
        for(int j = 1; j < A.length; j++){
            int key = A[j];
            int i = j - 1;
            while(i >= 0 && A[i] > key){
                A[i+1] = A[i];
                i = i - 1;
            }//end while
            A[i+1] = key;
        }//end for
    }//end procedure

    public static void shakerSort(int[] A){
        boolean swapped = true;
        while (swapped){
            swapped = false;
            for(int i = 0; i < A.length-2; i++){
                if(A[i] > A[i+1]){
                    swap(A, i, i+1);
                    swapped = true;
                }//end if
            }//end for

            if(!swapped) break;

            swapped = false;

            for(int i = A.length-2; i >= 0; i--){
                if(A[i] > A[i+1]){
                    swap(A, i, i+1);
                    swapped = true;
                }//end if
            }//end for
        }//end while
    }//end procedure



    public static void shellSort(int[] A){

        int n = A.length;
        int gap = n/2;

        while (gap>0){
            for(int i = gap; i < n; i++){
                int temp = A[i];
                int j = i;
                while(j >= gap && A[j-gap] > temp){
                    A[j] = A[j-gap];
                    j = j - gap;
                }//end while
                A[j] = temp;
            }//end for
            gap = gap/2;
        }//end while
    } //end procedure


    public static int[] radixSort(int[] A, int d){
        for(int pos = 1; pos <= d; pos++){
            A = countingSort(A, pos);
        }//end for
        return A;
    }//end procedure

    public static int[] countingSort(int[] A, int pos){
        int[] count = new int[10];
        int[] output = new int[A.length];
        int size = A.length;

        for(int i = 0; i<size;i++){
            int digit = getDigit(A[i], pos);
            count[digit] = count[digit] + 1;
        }//end for

        for(int i = 1 ; i < 10; i++){
            count[i] = count[i] + count[i-1];
        }//end for

        for(int i = size-1; i>=0; i--){
            int digit = getDigit(A[i], pos);
            count[digit] = count[digit] - 1;
            output[count[digit]] = A[i];
        }//end for
        return output;
    }//end procedure

    private static int getDigit(int number, int pos) {
        return (number / (int) Math.pow(10, pos - 1)) % 10;
    }//end function





}



