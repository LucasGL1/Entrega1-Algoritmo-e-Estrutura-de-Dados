public class implementacao5 {
    public static void main(String[] args) {
        for (int h =1; h<=110;h++){
            int result = f(h);
            System.out.println("Ponto " +h+ " : " + result);
        }
    }
    static int f(int n) {
        int i, j, k, res = 0, cont_op = 0;
        for (i = n / 2; i <= n; i += 3) {
            for (j = i; j <= i * i; j += 2) {
                for (k = i; k <= 2 * j; k += 1) {
                    res = res + n + j;
                    cont_op++;
                }
            }
        }
        return cont_op;
    }
}