public class palindrome {
    
    static int sum = 0;
    
    static void rev1(int n) {
        if (n == 0) {
            return;
        }
        int rev = n % 10;
        sum = sum * 10 + rev;
        rev1(n / 10);
    }
    
    public static void main(String[] args) {
        int original = 1234;  
        rev1(original);
        
        if (sum == original) {
            System.out.println(original + " is a palindrome");
        } else {
            System.out.println(original + " is NOT a palindrome");
        }
    }
}