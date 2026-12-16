public class base {
    // greeting function
    public static void greet(String x){
        System.out.println("Hello, " +  x);
    }

    // addition function
    public static void Add(int a, int b){
        int sum = a + b;
        System.out.println(sum);
    }
    // main class
    public static void main(String[] args) {
        greet("Sushant");

        Add(10,30);
    }
}
