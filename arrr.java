public class arrr {
    public static void main(String[] args) {
        int arr[] = { 10, 20, 30, 40 };
        int arr1[] = { 40, 50, 60 };
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr1.length; j++) {
                if (arr[i] == arr1[j]) {
                    System.out.print("The duplicate element is " + arr[i]);
                }
            }
        }

    }
}
