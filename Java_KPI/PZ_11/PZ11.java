public class PZ11 {
    public static void main(String[] args) {
        double a = 0.478;
        double b = -1.26;
        double c = 2.68;
        double d = 18.24;

        double y = 9 * (Math.asin(a) / Math.cos(Math.sqrt(Math.abs(b))))
                 + Math.pow(2.43, d)
                 + Math.log(c);

        System.out.println("Result y = " + y);
    }
}
