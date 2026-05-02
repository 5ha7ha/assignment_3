import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main{

    //sorting methods
    //bubble Sort
    static <T extends Comparable<T>> T[] bubbleSort(T[] arr){
        int n = arr.length;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n - i - 1; j++){
                if(arr[j].compareTo(arr[j+1]) > 0){
                    T temp =  arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }
    public static <T extends Comparable<T>> int binarySearch(T[] array, T target){
        int start = 0, end = array.length - 1;

        while( start <=end){
            int mid = (start + end)/2;
            int cmp = array[mid].compareTo(target);

            if (cmp == 0) return  mid;
            else if (cmp < 0) end = mid + 1;
            else start = mid - 1;
        }

        return -1;
    }
    public static  <T extends Comparable<T>> int simpleSearch(Object[] arr, T x){
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == x){
                return i;
            }
        }
        return -1;
    }
    //main
    public void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String str1 = scanner.nextLine();
        String str2 = scanner.nextLine();
        System.out.println(areAnagrams(str1, str2) ? "YES" : "NO");

        findSmallest(scanner);
        medianEle(scanner);
        shippingCap(scanner);
    }
    //task 1
    public static boolean areAnagrams(String str1, String str2){
        str1 = str1.replaceAll("//s", "").toLowerCase();
        str2 = str2.replaceAll("//s", "").toLowerCase();

        //if length not equal
        if(str1.length() != str2.length()) return false;

        //sort
        Character[] arr1 = new Character[str1.length()];
        for (int i = 0; i < str1.length(); i++) {
            arr1[i] = str1.charAt(i);  // autoboxed to Character
        }
        Character[] arr2 = new Character[str2.length()];
        for (int i = 0; i < str2.length(); i++) {
            arr2[i] = str2.charAt(i);  // autoboxed to Character
        }
        bubbleSort(arr1);
        bubbleSort(arr2);

        return Arrays.equals(arr1, arr2);
    }

    //task2
    public static void findSmallest(Scanner scan){
        int n = scan.nextInt();
        Integer[] arr = new Integer[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scan.nextInt(); // take each number from user
        }
        bubbleSort(arr);
        int smallestIndx = scan.nextInt();
        System.out.println(arr[smallestIndx - 1]);
    }

    //task3
    public static void medianEle(Scanner scan){
        int n = scan.nextInt();
        Integer[] arr = new Integer[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scan.nextInt(); // take each number from user
        }
        bubbleSort(arr);
        int median = arr.length /2;
        System.out.println(arr[median]);
    }
    //task4
    public static void shippingCap(Scanner scan){
        int n = scan.nextInt();
        int[] weights = new int[n];
        for (int i = 0; i < n; i++) {
            weights[i] = scan.nextInt();
        }
        int days = scan.nextInt();
        //search boundaries
        int left = 0;   // will become max
        int right = 0;  // will become sum

        for (int w : weights) {
            if (w > left) left = w;   // track max
            right += w;               // track sum
        }

        //binary search
        while (left < right) {
            int mid = left + (right - left) / 2;

            if (canShip(weights, days, mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        System.out.println("Minimum capacity: " + left);
    }
    public static boolean canShip(int[] weights, int days, int capacity) {
        int daysNeeded = 1;
        int currentLoad = 0;

        for (int w : weights) {
            if (currentLoad + w > capacity) {
                daysNeeded++;//start new day
                currentLoad = 0;
            }
            currentLoad += w;//continue adding load in same day
        }

        return daysNeeded <= days;
    }
}
