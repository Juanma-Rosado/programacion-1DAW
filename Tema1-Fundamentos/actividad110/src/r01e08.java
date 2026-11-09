void main() {
  // Pedimos la base
  double base = Double.parseDouble(IO.readln("Introduce la base del rectángulo: "));

  // Pedimos la altura
  double altura = Double.parseDouble(IO.readln("Introduce la altura del rectángulo: "));

  // Hacemos el calculo e imprimimos el resultado
  IO.println("El área del rectángulo es " + (base * altura));
}