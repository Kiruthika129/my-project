public class add {
    public static void main(String[] args) {
        int input = 12345;
        int sum = 0;
        while (input > 0) {
            int reverse = input % 10;
            sum = sum + reverse;
            input /= 10;
        }
        System.out.println(sum);
    }
}