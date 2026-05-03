
import java.util.Scanner;

public class  AppNumeros {
public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
    System.out.println("escriba un numero");
    double num1 = entrada.nextDouble();
    System.out.println("escriba otro numero");
    double num2 = entrada.nextDouble();{
    
 double sumar = (num1 + num2);
double multiplicar = (num1 * num2);
double dividir = (num1 / num2);
 
 System.out.println("el resultado de la suma es" + sumar);
System.out.println("el resultado de la multiplicacion es" + multiplicar);
System.out.println("el resultado de la division es" + dividir);
}

}
}