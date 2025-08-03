class addd {
    public static void main(String[] args) {
        int num = 12345;
        int a = num % 10;
        int b = num / 10;
        int c = b % 10;
        int d = b / 10;
        int e = d % 10;
        int f = d / 10;
        int g = f % 10;
        int h = f / 10;
        int cube = a * a * a * a * a + c * c * c * c * c + e * e * e * e * e + g * g * g * g * g + h * h * h * h * h;
        System.out.println(cube);
    }
}