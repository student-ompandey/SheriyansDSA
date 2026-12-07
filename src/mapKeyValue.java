import java.util.*;

public class mapKeyValue {
    static void main() {
        //frequency count
//        int[] arr = {10, 20, 10, 30, 20, 10};
//
//
//        Map<Integer, Integer> freqMap = new HashMap<>();
//
//
//        for (int num : arr) {
//            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
//        }
//
//
//        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
//            System.out.println(entry.getKey() + " -> " + entry.getValue());
//        }

        // WAP to find first repeating character
//        String str = "swiss";
//        HashMap<Character, Integer> map = new HashMap<>();
//        for(char ch : str.toCharArray()) {
//            map.put(ch, map.getOrDefault(ch, 0) + 1);
//        }
//        for(char ch : str.toCharArray()) {
//            if(map.get(ch)>1) {
//                System.out.println(ch);
//                break;
//            }
//        }

        // WAP to check wheather 2 string is anagram or not s1= listen s2 = silent
        String s1 = "listen";
        String s2 = "silent";

        if(Anagram(s1, s2)){
            System.out.println("Anagram");
        } else {
            System.out.println("Not Anagram");
        }


        // Method - 2
//        String s1 = "listen";
//        String s2 = "silent";
//
//        char[] arr1 = s1.toCharArray();
//        char[] arr2 = s2.toCharArray();
//
//        Arrays.sort(arr1);
//        Arrays.sort(arr2);
//
//        if (Arrays.equals(arr1, arr2)) {
//            System.out.println("Strings are Anagrams");
//        } else {
//            System.out.println("Strings are NOT Anagrams");
//        }


    }
    public static boolean Anagram(String s1, String s2) {
        if(s1.length() != s2.length()) return false;
        HashMap<Character, Integer> map = new HashMap<>();
        for(char ch : s1.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);

        }
        for(char ch : s2.toCharArray()) {
            if(!map.containsKey(ch) || map.get(ch)==0) {
                return false;
            }
            map.put(ch, map.get(ch)-1);
        }
        return true;



    }
}
