public class Main {
        public static void main(String[] args) {
            ERyder bike1 = new ERyder();
            bike1.printBikeDetails();

            System.out.println();

            ERyder bike2 = new ERyder("ERY-001", 85, true, 120.5);
            bike2.rde();
            bike2.printBikeDetails();
        }
    }
