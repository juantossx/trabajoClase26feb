package start;
import banco.Cuenta;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bienvenido al Banco El Ahorrador");
        System.out.println("Crea tu cuenta de banco ingresando el monto inicial que desea o 0 si desea iniciar con $0");
        float saldoInicial = scanner.nextFloat();
        Cuenta cuenta = new Cuenta(saldoInicial);
        int opcion = 0;
        while (opcion != 4){
            System.out.println("Menu");
            System.out.println("1. Depositar");
            System.out.println("2. Retirar");
            System.out.println("3. Ver saldo");
            System.out.println("4. Salir");
            opcion = scanner.nextInt();
            if (opcion == 1){
                System.out.print("Ingrese monto a depositar: ");
                float monto = scanner.nextFloat();
                cuenta.depositar(monto);

            } else if (opcion == 2) {
                System.out.print("Ingrese monto a retirar: ");
                float monto = scanner.nextFloat();
                cuenta.retirar(monto);

            } else if (opcion == 3) {
                cuenta.ver();

            } else if (opcion == 4) {
                System.out.println("Gracias por usar nuestro banco");
            }else {
                System.out.println("Opcion no valida, Intente nuevamente");
            }
        }
    }
}
