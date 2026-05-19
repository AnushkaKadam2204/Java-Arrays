import java.util.Arrays;
class ArraySorting{
    public static void main(String[] args){
        int[] ar = {63, 41, 36, 10, 7};
        // bubbleSort(ar);
        // selectionSort(ar);
        insertionSort(ar);
    }
    //Q. sort the array using insertion sort
    public static void insertionSort(int[] ar){
        for(int i=1; i<ar.length; i++){
            int key = ar[i];
            int j;
            for(j=i-1; j>=0 && ar[j]>key; j--){
                ar[j+1] = ar[j];
            }
            ar[j+1]=key;
        }
        System.out.println(Arrays.toString(ar));
    }

    //Q. sort the array using selection sort
    public static void selectionSort(int[] ar){
        for(int i=0; i<ar.length-1; i++){
            int minIndex = i;
            for(int j = i; j<ar.length; j++){
                if(ar[j]<ar[minIndex]){
                    minIndex=j;
                }
            }
            int temp = ar[i];
            ar[i] = ar[minIndex];
            ar[minIndex] = temp;
        }
        System.out.println(Arrays.toString(ar));
    }

    //Q. sort the array using bubble sort.
    public static void bubbleSort(int[] ar){
        for(int i = 0; i<ar.length-1; i++){
            for(int j=0; j<ar.length-1-i; j++){
                if(ar[j]> ar[j+1]){
                    int temp = ar[j];
                    ar[j] = ar[j+1];
                    ar[j+1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(ar));
    }
}