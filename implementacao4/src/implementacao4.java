public class implementacao4 {
    public static void main(String[] args) {
        for (int h =1; h<=110;h++){
            int result = f(h);
            System.out.println("Ponto: "+h+" : " + result);
        }
    }
    static int f (int n){
        int i,j,k,res=0,cont_op=0;
        for(i = 1; i <= n*n; i += 2){
            for(j = 2; j <= n+1; j += i+1){
                for( k = j/2; k <= i+1; k += j/2+1 ){
                    res=res+j+1;
                    cont_op++;
                }
            }
        }
        return cont_op;
    }
}