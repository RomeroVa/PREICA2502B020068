import java.util.Scanner;

public class chinyiVentas {
    public static void main(String[] args) {

        //declaracion de variables
        Scanner sc = new Scanner(System.in);
        String nombreProducto;
        double precio;
        int cantidad;
        double totalProducto = 0;
        double totalGeneral = 0;
        int ventasAltas = 0;
        int ventasBajas = 0;

        System.out.println("Ingrese el numero de productos a registrar: ");
        int numElementos = sc.nextInt();
        sc.nextLine();

        //ciclo for 
        for (int i = 0; i < numElementos; i++) {
            
            System.out.print("Por favor ingrese el nombre del producto: ");
            nombreProducto = sc.nextLine();

            System.out.print("Por favor ingrese el precio unitario: ");
            precio = sc.nextDouble();

            System.out.print("Por favor ingrese la cantidad vendida: ");
            cantidad = sc.nextInt();

            // Buena practica de limpiar el buffer jeje
            sc.nextLine();

            totalProducto = precio * cantidad;

             // Logica para definir las ventas altas de las bajas
            if (totalProducto >= 100000) {
                ventasAltas++;
            } else if (totalProducto < 50000) {
                ventasBajas++;
            }

            // Suma total
            totalGeneral += totalProducto;
        }

                // Mostrar los resultados totales
        System.out.println("\n --- RESUMEN DEL DIA ---");
        System.out.println("Total general del dia: "+ totalGeneral);
        System.out.println("Productos con ventas altas: "+ ventasAltas);
        System.out.println("Productos con ventas bajas: "+ ventasBajas);

        // Mostrar el mensaje adicional
        if (totalGeneral < 200000) {
            System.out.println("Pocas ventas hoy");
        } else if (totalGeneral >= 200000 && totalGeneral <= 499999 ) {
            System.out.println("Dia regular");
        } else {
            System.out.println("Buen dia de ventas!");
        }

        sc.close();

    }
}
