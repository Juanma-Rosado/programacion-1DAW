void main() {
  // Creo la constante IVA (Que es siempre el 21%)
  double IVA = 0.21;

  // Creo la variable base
  double base = Double.parseDouble(IO.readln("Introduce la base imponible: "));

  // Imprimo el resultado
  IO.println("El total de la factura sumando el IVA es " + (base + base * IVA) + "€");
}