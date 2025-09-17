public class PZ12 {
    public static void main(String[] args) {
        double a = 1.478;
        double b = 9.26;
        double c = 0.68;
        double d = 2.24;

        double y = 6 * Math.pow(Math.sin(2 * a), Math.log10(b))
                 + Math.sqrt(c) * Math.cosh(-d);

        System.out.println("Result y = " + y);
    }
}
