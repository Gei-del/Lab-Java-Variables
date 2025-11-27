import java.util.Scanner;

public class Facturacion {
    public static void main (String[] args) {

        String nombreproducto;
        double precioproducto;
        int cantidad;
        final double IMPUESTO = 0.21;
        double dineroCliente;

        // ingreso de datos
        Scanner sc = new Scanner(System.in);

        System.out.println("ingrese el nombre del producto: ");
        nombreproducto = sc.next();

        System.out.println("ingrese el precio: ");
        precioproducto = sc.nextDouble();

        System.out.println("ingrese cantidad del producto: ");
        cantidad = sc.nextInt();

        System.out.println("ingresar el dinero del cliente: ");
        dineroCliente = sc.nextDouble();

        double subtotal = precioproducto * cantidad;
        double totalImpuesto = subtotal + IMPUESTO;
        double totalApagar = subtotal + totalImpuesto;

        // Mostrar resultados del producto
        System.out.println("\n----- FACTURA -----");
        System.out.println("Producto: " + nombreproducto);
        System.out.println("Precio unitario: $" + precioproducto);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("impuesto (21%): $" + totalImpuesto);
        System.out.println("Total a pagar: $" + totalApagar);

        if (dineroCliente >= totalApagar) {
            double cambio = dineroCliente - totalApagar;
            System.out.println("\nPago exitoso. Cambio: $" + cambio);
        } else {
            double faltante = totalApagar - dineroCliente;
            System.out.println("\nSaldo insuficiente. Le faltan: $" + faltante);
        }

        sc.close();
    }

}