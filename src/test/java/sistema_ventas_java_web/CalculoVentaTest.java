package sistema_ventas_java_web;

//IMPORTANTE: Asegúrate de que estos sean los imports correctos
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class CalculoVentaTest {

 @Test
 public void testCalcularTotalVenta() {
     double precioProducto = 15.90;
     int cantidad = 3;
     double totalEsperado = 47.70;
     
     double totalReal = precioProducto * cantidad;
     
     // El delta 0.001 es para errores de redondeo en decimales
     assertEquals(totalEsperado, totalReal, 0.001, "El cálculo del total es incorrecto");
 }
}