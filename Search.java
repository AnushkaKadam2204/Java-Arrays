import java.util.Arrays;
class Search{
    public static void main(String [] args){
        int[] ar={10,2,4,5,22,44,6,38,99,3,9};
        int ele = 3;
        // System.out.println(sentinelSearch(ar,ele));
        // binarySearch(ar,2);
    }

    public static int sentinelSearch(int[] ar, int ele){
        if(ar[ar.length-1]==ele){
            return  ar.length-1;
        }else{
            ar[ar.length-1]=ele;
            int i= 0;
            while(ar[i]!=ele){
                i++;
            }
            return i<ar.length-1 ? i:-1;
        }
    }
    // public static void binarySearch(int[] ar, int search){
    //     int start=0, end=ar.length-1, mid=(start+end)/2;
    //     while(start<=end){
    //         if(ar[mid]==search){
    //             System.out.println("element found at index"+mid);
    //             break;
    //         }
    //         else if(search>ar[mid]){
    //             start =mid+1;
    //         }
    //         else{
    //             end = mid-1;
    //         }
    //         mid=(start+end)/2;
    //     }
    // }
}