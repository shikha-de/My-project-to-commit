class Method {
    void test() {
        System.out.println("Hello");
    }
    int test1() {
        System.out.println("Hii");
        return 10;
    }
    public static void main(String[] args){
      Method a = new Method();
      a.test();
      int result = a.test1();
      System.out.println(result);

    }
}