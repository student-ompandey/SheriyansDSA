package Practice_Day1_Arrays;
import java.util.*;
public class Left_Rotate_By_1 {
    static void main() {
        int arr[] = {1, 4, 6, 3, 2};
        int n = arr.length;
        int temp = arr[0];
        for(int i=0;i<n-1;i++){
            arr[i] = arr[i+1];
        }
        arr[n-1] = temp;
        System.out.println(Arrays.toString(arr));
    }
}
