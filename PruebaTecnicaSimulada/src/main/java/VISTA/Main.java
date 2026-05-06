package VISTA;

import java.util.Scanner;

public class Main {

    public static int Validacion(int minimo, int maximo, String mensaje) {
        Scanner sc = new Scanner(System.in);
        int numero = 0;
        boolean continuar = true;

        while (continuar) {
            try {
                System.out.print(mensaje);
                numero = Integer.parseInt(sc.nextLine());
                if (numero >= minimo && numero <= maximo) {
                    continuar = false;
                } else {
                    System.out.println("Opcion fuera de rango " + minimo + "-" + maximo + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Solo se aceptan numeros enteros.");
            }
        }
        return numero;
    }
    
    public static double validarDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Double.parseDouble(new Scanner(System.in).nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingresa un número valido.");
            }
        }
    }

    public static void main(String[] args) {

        int opcion;

        do {

            System.out.println("""
                           
                           /////////////////////////////////////////
                           
                               BIENVENIDO A REGISTRAR UN PRODUCTO
                          
                           /////////////////////////////////////////
                           
                           
                           1. Registrar Producto
                           2. Listar Productos
                           3. Buscar Productos por ID
                           4. Actualizar precio o stock
                           5. Eliminar Producto
                           6. Salir
                           
                           """);
            
            opcion = Validacion(1, 6, "Seleccione una opcion disponible");

            switch (opcion) {
                case 1:
                break;
                
                case 2:
                break;
                
                case 3:
                break;
                
                case 4:
                break;
                
                case 5:
                break;
                
                case 6  :
                break;
                
            }
            
        } while (opcion != 6);

    }
}
