public class searchMountain {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 3, 1 };
        int result = search(arr, 3);
        System.out.println(result);

    }
public static int search(int[] array , int target) {

      int peakNumber =   mountain(array);
       int result =  binarySearch(0, peakNumber, array, target);
       if(result == -1) {
           result = orderAgnosticBS(array, target ,peakNumber + 1 , array.length -1);
       }
       return result;
    }

   public static  int mountain(int[] array) {
       int s = 0;
       int e =  array.length - 1;
       int mid = s + (e-s)/2;
       while(s < e) {
           if(array[mid] > array[mid + 1]){
               e = mid; //You are in dec part of array
               // this may be the ans, but look at left
               // this is why end != mid - 1;
           }
           else  {
               // you are in increase part of the array
               s = mid + 1; // because we know that mid + 1 element > mid element
           }
           mid = (s + e)/2;
       } return s;

   }
    static int binarySearch(int start, int end, int[] arr, int target){
        while(start <= end){
            int mid = start + (end-start)/2;
            if(target == arr[mid]){
                return mid;
            }
            if(target > arr[mid]){
                start = mid +1;
            }
            else{
                end = mid -1;
            }
        }
        return -1;
    }
    static int orderAgnosticBS( int[] arr, int target, int start, int end){
        boolean isAsc = arr[start] < arr[end];
        while(start <= end){
            int mid = start + (end-start)/2;

            if(target == arr[mid]){
                return mid;
            }
            if(isAsc){
                if(target < arr[mid])
                {
                    end = mid -1;
                } else {
                    start = mid +1;
                }

            }
            else{
                if(target > arr[mid]) {
                    end = mid - 1;
                }
                 else {
                     start = mid +1;
                }

            }
        }
        return -1;
    }
}
