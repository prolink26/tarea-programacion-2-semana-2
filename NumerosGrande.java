
import java.util.Scanner;

public class  NumerosGrande {
public static void main(String[] args) {
    int numero1;
    int numero2;
    Scanner entrada = new Scanner(System.in);
    System.out.println("escriba un numero");
     numero1 = entrada.nextInt();
    System.out.println("escriba otro numero");
     numero2 = entrada.nextInt();
if(numero1 > numero2){
System.out.println("el numero es mayor es" + numero1);
} else if(numero2 > numero1){
    System.out.println("el numero es mayor es" + numero2);
} else{
    System.out.println("los numeros son iguales");
} 
}



    }


