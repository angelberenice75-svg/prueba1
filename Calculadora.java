package calculadora;
import java.util.Scanner;

public class Calculadora {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Bienvenido a la Calculadora");
        Calculadora calc = new Calculadora();
        int op;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicacion");
            System.out.println("4. Division");
            System.out.println("5. Salir");
            System.out.print("Digite una opcion: ");
            op = sc.nextInt();

            switch(op) {
                case 1:
                    calc.suma();
                    break;
                case 2:
                    calc.resta();
                    break;
                case 3:
                    calc.multiplicacion();
                    break;
                case 4:
                    calc.division();
                    break;
                case 5:
                    System.out.println("...");
                    break;
                default:
                    System.out.println("Opcion invalida, intente de nuevo.");
            }
        } while(op != 5);
    }

   
    public void suma() {
        String continuar;
        do {
            System.out.print("Digite el primer numero: ");
            double num1 = sc.nextDouble();
            System.out.print("Digite el segundo numero: ");
            double num2 = sc.nextDouble();
            System.out.println("Resultado: " + (num1 + num2));

            System.out.print("¿Desea realizar otra suma? (s/n): ");
            continuar = sc.next();
        } while(continuar.equalsIgnoreCase("s"));
    }

    public void resta() {
        String continuar;
        do {
            System.out.print("Digite el primer numero: ");
            double num1 = sc.nextDouble();
            System.out.print("Digite el segundo numero: ");
            double num2 = sc.nextDouble();
            System.out.println("Resultado: " + (num1 - num2));

            System.out.print("¿Desea realizar otra resta? (s/n): ");
            continuar = sc.next();
        } while(continuar.equalsIgnoreCase("s"));
    }

    public void multiplicacion() {
        String continuar;
        do {
            System.out.print("Digite el primer numero: ");
            double num1 = sc.nextDouble();
            System.out.print("Digite el segundo numero: ");
            double num2 = sc.nextDouble();
            System.out.println("Resultado: " + (num1 * num2));

            System.out.print("¿Desea realizar otra multiplicacion? (s/n): ");
            continuar = sc.next();
        } while(continuar.equalsIgnoreCase("s"));
    }

    public void division() {
        String continuar;
        do {
            System.out.print("Digite el primer numero: ");
            double num1 = sc.nextDouble();
            System.out.print("Digite el segundo numero: ");
            double num2 = sc.nextDouble();
            if(num2 == 0) {
                System.out.println("Error: No se puede dividir entre cero.");
            } else {
                System.out.println("Resultado: " + (num1 / num2));
            }

            System.out.print("¿Desea realizar otra division? (s/n): ");
            continuar = sc.next();
        } while(continuar.equalsIgnoreCase("s"));
    }
}