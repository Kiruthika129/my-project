public class swap {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 6 };
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= 5) {
                arr[i] = 5;

            }
            System.out.println(arr[i]);
        }
    }
}
