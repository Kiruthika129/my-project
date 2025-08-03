public class revadd {
    public static void main(String[] args) {
        int num = 153;
        int a = num % 10;
        int b = num / 10;
        int c = b % 10;
        int d = b / 10;
        int sum = a * a * a + c * c * c + d * d * d;
        boolean res = (num == sum);
        System.out.println("Given number " + num + " 5is Armstrong: " + res);

    }
}
