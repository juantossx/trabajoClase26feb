package banco;

public class Cuenta {
    // Atributo
    private float saldo;
    // Constructor 1
    public Cuenta(){
        this.saldo = 0;
    }
    // Constructor 2
    public Cuenta(float saldoInicial){
        if (saldoInicial >= 0){
            this.saldo = saldoInicial;
        }else {
            this.saldo = 0;
            System.out.println("El saldo no puede ser negativo. su cuenta se abrira con $0");
        }
    }
    // Metodos
    public void depositar(float monto){
        if (monto > 0){
            saldo = saldo + monto;
            System.out.println("El Deposito fue exitoso, saldo es: " + saldo);
        }else {
            System.out.println("El monto debe ser mayor a 0");
        }
    }
    public void retirar(float monto){
        if (monto <= 0){
            System.out.println("El retiro debe ser mayor a 0");
        } else if (monto > saldo) {
            System.out.println("Saldo insuficiente. Su saldo es: " + saldo);
        }else {
            saldo = saldo - monto;
            System.out.println("El retiro fue exitoso. Su saldo es: " + saldo);
        }
    }
    public void ver(){
        System.out.println("Su saldo es: " + saldo);
    }
}
