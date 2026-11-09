void main() {
  // Constantes
  final double IMPORTE_MINIMO = 100;
  final double DESCUENTO = 0.20; 
  
  // Imprimimos la cabecera
  IO.println("DESCUENTOS AL COMPRAR");
  
  // Solicitamos el importe original
  double importeOriginal = Double.parseDouble(IO.readln("Introduce el importe de la compra en euros: "));
  
  // Hacemos los calculos
  if (importeOriginal > IMPORTE_MINIMO) {
    IO.println("Como la compra es superior a " + IMPORTE_MINIMO + "€ la compra tiene un " + (DESCUENTO * 100) + "% de descuento. "
        + "El importe a pagar es de " + (importeOriginal - (importeOriginal * DESCUENTO)) + "€");
  } else {
    IO.println("No tienes descuento, el importe a pagar es de " + importeOriginal + "€");
  }

}