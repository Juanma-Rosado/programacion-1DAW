void main() {
  // Pedimos el salario base
  final double SALARIO_BASE = Double.parseDouble(IO.readln("Introduce el salario base: "));

  // Pedimos el valor de la primera venta
  double venta1 = Double.parseDouble(IO.readln("Introduce el valor de la primera venta: "));

  // Pedimos el valor de la segunda venta
  double venta2 = Double.parseDouble(IO.readln("Introduce el valor de la segunda venta: "));

  // Pedimos el valor de la tercera venta
  double venta3 = Double.parseDouble(IO.readln("Introduce el valor de la tercera venta: "));

  // Calculamos el salario final
  double salarioFinal = SALARIO_BASE + ((venta1 + venta2 + venta3) * 0.1);

  // Imprimimos el resultado
  IO.println("El salario final del vendedor es de " + salarioFinal + "€");

}