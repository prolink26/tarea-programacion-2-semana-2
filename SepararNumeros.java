
import java.util.Scanner;

public class SepararNumeros{
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero;
        System.out.println("ingrese un numero de 5 digitos");
        numero = entrada.nextInt();
        int n1 = (numero/10000);
        int n2 = (numero/1000) % 10;
        int n3 = (numero/100) % 10;
        int n4 = (numero/10) % 10;
        int n5 = (numero/1) % 10;
        System.out.println(n1 + " " + n2 + " " + n3 + " " + n4 + " " + n5);



       


    
       

    }
}