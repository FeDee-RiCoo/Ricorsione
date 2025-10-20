import java.rmi.server.RemoteStub;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner in = new Scanner(System.in);
        System.out.println("Inserire un numero su cui calcolare il fattoriale");
        int n = in.nextInt();
        System.out.printf("fibonacci di %d = %d", n, fibonacci(n));

        in.close();
    }

    public static int fattoriale(int n) {

        // condizione di uscita
        if (n == 1)
            return 1; // caso banale: fattoriale(1) = 1

        System.out.println("Valore parziale fattoriale: " + n);
        return n * fattoriale(n - 1);

    }

    public static int fibonacci(int n) {
        // condizione di uscita
        if (n == 0)
            return 1; // caso base: fibonacci(0) = 1
        if (n == 1)
            return 1; // caso base: fibonacci(1) = 1
        // caso ricorsivo
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static int diagonali(int n) {
        if (n == 3 || n == 2 || n == 1 || n == 0)
            return 0; // caso base

        return (n - 2) + diagonali(n - 1);

    }
}