public class Fact {
    int factorial(int n) {
        int fact = 1;
        for(int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        return fact;

    }
    public static void main(String[] args) {
        Fact obj = new Fact();
        int result = obj.factorial(5);
        System.out.println("Factorial = "+result);
    }
}
