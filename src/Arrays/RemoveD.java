package Arrays;

import java.util.HashSet;

public class RemoveD {
    static void main() {
        int arr[] = {1, 2, 4, 1, 4};
        int n = arr.length;
        HashSet<Integer> hs = new HashSet<>();
        for(int num : arr) {
            hs.add(num);
        }
        System.out.println(hs);
    }
}
