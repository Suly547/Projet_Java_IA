public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("C'est le Main");
        try {
            int a = 5/0;
        } catch (Exception e) {
            System.err.println(e);
        }
    }
}