import java.util.Random;

class exercise03 {
    public static void main(String[] args) {
        Random r = new Random();
        int N = 10;
        int[] array = new int[N];

        for (int i = 0; i < N; i++) {
            array[i] = r.nextInt();
            System.out.println(array[i] + " ");

        }
    }
}
