package Practice_Day1_Arrays;

public class Check_Sorted {
    static void main() {
        int arr[] = {3, 1, 4, 6, 2};
        int n = arr.length;
        boolean flag = true;
        for(int i=1;i<n;i++){
            if(arr[i]<arr[i-1]){
                flag = false ;
            }
        }
        if(flag) System.out.println("Sorted");
        else System.out.println("Not Sorted");


    }
}
