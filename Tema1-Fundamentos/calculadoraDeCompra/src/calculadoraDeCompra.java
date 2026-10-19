void main() {
  // Creamos la constante del IVA
  final double IVA = 0.21;
  
  
  // Pedimos el precio unitario del producto
  double precioUnitarioProducto = Double.parseDouble(IO.readln("Introduce el precio unitario del producto (en euros): "));
  
  // Pedimos el numero de unidades, sin decimales
  int numeroUnidades = Integer.parseInt(IO.readln("Introduce el número de unidades: "));
  
  // Pedimos el porcentaje de descuento, con decimales
  double porcentajeDescuento = Double.parseDouble(IO.readln("Introduce el porcentaje de descuento: "));
  
  
  // Calculamos el subtotal
  double subtotal = precioUnitarioProducto * numeroUnidades;
  
  // Calculamos el descuento en euros
  double descuento = subtotal * (porcentajeDescuento / 100);
  
  // Calculamos la base imponible
  double baseImponible = subtotal - descuento;
  
  // Calculamos el IVA en euros
  double ivaTotal = baseImponible * IVA;
  
  // Calculamos el total a pagar
  double total = baseImponible + ivaTotal;
  
  // Calculamos si el envío es gratis (true si el total es de 50€ o más)
  boolean envioGratis = total >= 50;
  
  // Calculamos si la compra es grande (true si el total supera los 100€ y hay más de 5 unidades)
  boolean compraGrande = (total > 100) && (numeroUnidades > 5);
  
  
  // Imprimimos los resultados
  IO.println("El precio unitario por producto es " + precioUnitarioProducto + "€, son " + numeroUnidades + " unidades, "
      + "tienes un descuento del " + porcentajeDescuento + "%");
  
  IO.println("Subtotal: " + subtotal + "€");
  IO.println("Descuento: " + descuento + "€");
  IO.println("Base imponible: " + baseImponible + "€");
  IO.println("IVA en euros: " + ivaTotal + "€");
  IO.println("Total a pagar: " + total + "€");
  IO.println("¿El envío es gratis?: " + envioGratis);
  IO.println("¿La compra es grande?: " + compraGrande);
}