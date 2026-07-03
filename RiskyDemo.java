public class RiskyDemo {

    static int risky(int x) {
        try {
            if (x == 0) throw new ArithmeticException();
            return 10 / x;
        } catch (ArithmeticException e) {
            System.out.println("caught");
            return -1;
        } finally {
            System.out.println("done");
        }
    }

    public static void main(String[] args) {
        System.out.println("risky(0) = " + risky(0));
        System.out.println("risky(2) = " + risky(2));
    }
}
