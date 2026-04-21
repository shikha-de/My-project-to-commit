public class Test {
    int sum(int a,int b) {
        return (a+b);
    }
    public static void main(String[] args) {
        Test a = new Test();
        int res = a.sum(56,100);
        System.out.println("The sum is : "+res);
    }
}
