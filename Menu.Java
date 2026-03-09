public class Menu {
    import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            int opcion = 0;

            while (opcion != 5) {
            System.out.println("===== SISTEMA E-COMMERCE =====");
            System.out.println("1. Mostrar 3 productos mas vendidos");
            System.out.println("2. Ver vendedor con mayor facturación");
            System.out.println("3. Mostrar Ventas totales por ciudad de clientes");
            System.out.println("4. Buscar productos por categoria ordenados por precio");
            System.out.println("5. Generar reporte de ventas por vendedor");
             System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();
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
                    // Quin sea
                default:
                    System.out.println("Opción inválida");
            }

        }
    }
}}
}