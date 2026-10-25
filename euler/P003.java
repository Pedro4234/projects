public class P003 {
    public static void main(String[] args) {

        long num = 600_851_475_143l;
        for (int i = 2; i <= Math.sqrt(num) ;i++) {
            if (num % i == 0) {

                num = num/i;
                System.out.printf("%d is num%n",num);
                System.out.printf("%d is i %n",i);
            
            }
        }
        System.out.println(num);  
    }
}
