import java.util.Arrays;
import java.util.Scanner;

public class Arr3 {
    public static void main(String[] args){
        int [] ar1 = {1,2,3,2,4,5,3,6,1};
        // removeDuplicate(ar1);
        // segregate(ar1);
        // largest(ar1);
        // smallest(ar1);
        // secondLargest(ar1);
        secondSmallest(ar1);
    }

    //Q1. Remove all the duplicate elements in the array.
    public static void removeDuplicate(int[] ar1){
        int[] newArr = new int [ar1.length];
        int n = ar1.length;
        int size = 0;
        for(int i=0; i<n; i++){
            boolean isDuplicate = false;
            for(int j=0; j<i; j++){
                if(ar1[i]==ar1[j]){
                    isDuplicate = true;
                    break;
                }
            }
            if(!isDuplicate){
                newArr[size++] = ar1[i];
            }
        }
        System.out.println(Arrays.toString(newArr));
        System.out.println(Arrays.toString(ar1));
    }

    //Q2. Segregate the unique and duplicate elements in the array.
    public static void segregate(int[] ar1){
        int n = ar1.length;
        int[] uni = new int [n];
        int u =0;
        int[] dup = new int [n];
        int d = 0;
        for(int i=0; i<n; i++){
            int count = 0;
            for(int j=0; j<n; j++){
                if(ar1[i]==ar1[j]){
                    count++;
                }
            }
            boolean isDup = false;
            for(int k=0; k<i; k++){
                if(ar1[i]==ar1[k]){
                    isDup = true;
                    break;
                }
            }
            if(count==1){
                uni[u++] = ar1[i];
            }
            if(count>1 && !isDup){
                dup[d++] = ar1[i];
            }
        }
        System.out.println("Unique elements: " + Arrays.toString(uni));
        System.out.println("Duplicate elements: " + Arrays.toString(dup));
    }
    
    //Q3. largest element in array
    public static void largest(int[] ar1){
        int largest = ar1[0];
        for(int i=1; i<ar1.length; i++){
            if(largest < ar1[i]){
                largest = ar1[i];
            }
        }
        System.out.println(largest);
    }

    // Q4. smallest element in array
    public static void smallest(int[] ar){
        int smallest = ar[0];
        for(int i=1; i<ar.length; i++){
            if(smallest > ar[i]){
                smallest = ar[i];
            }
        }
        System.out.println(smallest);
    }

    // Q5. second largest element array
    public static void secondLargest(int[] ar){
        int largest = ar[0];
        int secLargest=0;
        for(int i=1; i<ar.length; i++){
            if(largest< ar[i]){
                secLargest = largest;
                largest = ar[i];
            }
        }
        System.out.println(secLargest);
    }

    //Q6. second smallest element in array
    public static void secondSmallest(int[] ar){
        int smallest = Integer.MAX_VALUE;
        int secSmallest = Integer.MAX_VALUE;
        for(int i = 0; i<ar.length; i++){
            if(smallest>ar[i]){
                secSmallest = smallest;
                smallest = ar[i];
            }else if(smallest<ar[i] && secSmallest>ar[i]){
                secSmallest = ar[i];
            }
        }
        System.out.println(secSmallest);
    }
}
