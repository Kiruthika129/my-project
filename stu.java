public class stu {
    public static void main(String[] args) {
        String arr[] = { "ANSP", "tneduts", "ma_I" };
        for (int i = 2; i <= arr.length; i--) {
            if (arr[i].equals("ANSP")) {
                arr[i] = "PSNA";
            } else if (arr[i].equals("tneduts")) {
                arr[i] = "student";
            } else if (arr[i].equals("ma_I")) {
                arr[i] = "I'm";
            }
            System.out.println(arr[i]);

        }
    }

}
