package Arrays;

public class ThreeLar {
    static void main() {
        int arr [] = {1, 2, 34, 4, 6};
        int n = arr.length;
        int fLargest = arr[0];
        int sLargest = arr[0];
        int tLargest = arr[0];

        for(int i=1;i<n;i++) {
            if(arr[i]>fLargest) {
                sLargest = fLargest;
                tLargest = sLargest;
                fLargest = arr[i];

            }
            if(arr[i]>sLargest && arr[i]!=fLargest) {
                tLargest = sLargest;
                sLargest = arr[i];
            }
            if(arr[i]>tLargest && arr[i]!=sLargest &&  arr[i]!=fLargest) {
                tLargest = arr[i];
            }
        }
        System.out.println(fLargest);
        System.out.println(sLargest);
        System.out.println(tLargest);


    }
}
