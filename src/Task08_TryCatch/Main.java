package Task08_TryCatch;

public class Main {
    public static void main(String[] args){
        int a = 0;
        int b = 1;

        try {
            int c = b / a;
        } catch (ArithmeticException e){
            System.out.println(e);
        } catch (Exception e) {
            System.out.println(e);
        }
        finally {
            System.out.println("Hello");
        }
    }
}
