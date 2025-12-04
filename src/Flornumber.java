public class Flornumber {
    public static void main(String[] args) {
        char[] arr = { 'x', 'x', 'y', 'y'};
        char ans = ceilingChar(arr, 'z');
        System.out.println(ans);
    }
    static char ceilingChar(char[] arr, char target){
        int start = 0;
        int end = arr.length -1;
        int mid = 0;

        while(start <= end){
            mid = start + ( end - start)/2;
            if(target >= arr[mid]){
                start = mid +1;
            }
            else if(target < arr[mid]){
                end = mid -1;
            }
        }
        if(start < arr.length){
            return arr[start];
        }
        return arr[0];

    }
}
