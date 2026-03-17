package classlearn;

public class SmallestElement {
    public static void main(String[]args) {
        int[] arr = {3,7,9,2,14};
        int min = arr[0];

        for(int i=1;i<arr.length;i++) {
            if(arr[i]<min){
                min = arr[i];
            }
        }
        System.out.println("Smallest element :"+min);
    }
}
