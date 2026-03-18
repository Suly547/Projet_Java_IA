public class Main {
    /**
     * TEST
     * @author Sulyvan
     * @param args
     * @throws Exception
     */
    public static void main(String[] args) throws Exception {
        System.out.println("C'est le Main");
        // test exceptions
        try {
            int a = 5/0;
        } catch (Exception e) {
            System.err.println(e);
        }
    }
}