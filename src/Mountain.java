public class Mountain {
    public static void main(String[] args) {
        int[] arr = {1, 6, 3, 1, 0 };
        int result = mountain(arr);
        System.out.println(result);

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
}
