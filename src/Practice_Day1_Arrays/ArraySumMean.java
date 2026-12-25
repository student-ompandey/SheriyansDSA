package Practice_Day1_Arrays;
import java.util.*;

public class ArraySumMean {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        int sum = 0;
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        for(int i=0;i<n;i++){
            sum+=arr[i];
        }
        double mean = (double) sum/n;
        System.out.println(sum);
        System.out.println(mean);
    }
}
