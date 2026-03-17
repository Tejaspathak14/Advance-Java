package classlearn;

import java.sql.SQLOutput;

public class LargestElement {
    public static void main(String[]args) {
        int[] arr = {3,7,9,2,5};
        int max = arr[0];

        for(int i=1;i<arr.length;i++){
            if(arr[i]> max){
                max = arr[i];
            }
        }
        System.out.println("Largest element :" +max);
    }
}
