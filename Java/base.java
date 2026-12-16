public class base {
    // greeting function
    public static void greet(String x){
        System.out.println("Hello, " +  x);
    }

    public static void prob(int a, int b){
        int sum = a + b;
        System.out.println(sum);
    }
    public static void main(String[] args) {
        greet("Sushant");

        prob(10,30);
    }
}
