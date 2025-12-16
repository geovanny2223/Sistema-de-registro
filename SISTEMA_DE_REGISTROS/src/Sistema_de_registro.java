import java.util.Scanner;

public class Sistema_de_registro {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("ingresa el limite maximo:");
        float limite = sc.nextFloat();

        System.out.println("ingresa el nombre del producto:");
        String nombre = sc.next();

        System.out.println("ingresa el precio base:");
        float precio = sc.nextFloat();

        while (precio <= 0) {
            System.out.println("ingresa un precio positivo:");
            precio = sc.nextFloat();
        }

        System.out.println("Tiene iva ingrese 1 para sı y 0 para no");
        float coniva = sc.nextFloat();

        while (coniva != 0 && coniva != 1) {
            System.out.println("opcion invalida, ingresa 1 o 0:");
            coniva = sc.nextInt();
        }

        float iva = 0;
        if (coniva == 1) {
            iva = precio * 0.12f;
        }

        float imc = precio * 0.015f;
        float preciofinal = precio + iva + imc;

        System.out.println("precio base = " + precio);
        System.out.println("con iva = " + iva);
        System.out.println("con imc = " + imc);
        System.out.println("precio final = " + preciofinal);
    }
}