void main() {
  // Pido el iva al usuario
  double iva = Double.parseDouble(IO.readln("Introduce el iva en % (Ej:0.21): "));

  // Pido la base imponible
  double baseImponible = Double.parseDouble(IO.readln("Introduce la base imponible: "));

  // Imprimo el resultado
  IO.println("El total de la factura sumando el IVA es " + (baseImponible + baseImponible * iva) + "€");
}