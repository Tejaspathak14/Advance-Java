package trainingprogram;

public class Max {
    public static void main(String[] args) {
        int[] arr = {5, 79, 102, 4};
//        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < (arr.length - 1); j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
//            if(arr[i]<max){
//                max = arr[i];
//            }
//        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
