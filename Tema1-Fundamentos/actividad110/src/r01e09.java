void main() {
  // Pedimos la base
  double base = Double.parseDouble(IO.readln("Introduce la base del triángulo: "));

  // Pedimos la altura
  double altura = Double.parseDouble(IO.readln("Introduce la altura del triángulo: "));

  // Hacemos el calculo e imprimimos el resultado
  IO.println("El área del triángulo es " + ((base * altura) / 2));
}