package Practice_Day1_Arrays;

public class Se_Gre_Ele {
    static void main() {
        int arr[] = {3, 1, 4, 6, 2};
        int n = arr.length;
        int first_gre = Integer.MIN_VALUE;
        int Sec_gre = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i]>first_gre){
                Sec_gre = first_gre;
                first_gre = arr[i];
            }
            else if(arr[i]>Sec_gre && Sec_gre!=first_gre){
                Sec_gre = arr[i];
            }
        }
        System.out.println(first_gre);
        System.out.println(Sec_gre);
    }
}
