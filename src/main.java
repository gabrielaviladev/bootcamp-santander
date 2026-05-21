import java.util.Scanner;

public class main {

    public  static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int contadorNumero = 0;

        while (contadorNumero <= 10) {
            System.out.println(contadorNumero);
            contadorNumero += 3;
        }

        sc.close();
    }
}
