public class MaximumProduct{
    public static void main(String[] args) {
        int n=10;
        
        System.out.println(maxprod(n));
    }
    public static int maxprod(int n){
        if(n==0 ||n==1){
            return 0;
        }
        int maxp=0;
        for(int i=1;i<n;i++){
            maxp=Math.max(maxp,Math.max(i*(n-i),maxprod(n-i)*i));
        }
        return maxp;
    }
}