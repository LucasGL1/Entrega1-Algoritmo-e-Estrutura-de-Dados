public class Implementacao1 {
    public static void main(String[] args) {
        for (int h =1; h<=100;h++){
            int result = f(h);
            System.out.println(h + " : " + result);
        }
    }
    static int f(int n) {
        int i, j, k, res = 0;
        int count_op = 0;
        for (i = 1; i <= n * n; i += 1) {
            for (j = 1; j <= i; j += 2) {
                for (k = n + 1; k <= 2 * i; k += i * j) {
                    res = res + k + 1;
                    count_op++;
                }
            }
        }
        return count_op;
    }
}