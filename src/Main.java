//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {//TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        int[] arr = { 2, 3, 5, 9, 14, 16, 18};
        int ans = ceilingNumber(arr, 20 );
        System.out.println(ans);
    }

    static int ceilingNumber(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        int mid = 0;

        if(target > arr[end]){
            System.out.println("No the greater element");
            return 0;
        }
        while (end >= start) {
            mid = start + (end-start)/2;
            if (target == arr[mid]) {
                return arr[mid];
            }
            if (target < arr[mid]) {
                end = mid -1;
            }
            else if (target > arr[mid]) {
                start = mid + 1;
            }

        }
        return arr[start];
    }
}
