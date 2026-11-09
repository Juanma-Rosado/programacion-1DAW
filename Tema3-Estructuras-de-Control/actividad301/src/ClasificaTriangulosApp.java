void main() {
  // Imprimimos la cabecera
  IO.println("PROGRAMA CLASIFICADOR DE TRIÁNGULOS");

  // Solicitamos la longitud de los lados
  double lado1 = Double.parseDouble(IO.readln("Introduce la longitud del primer lado: "));
  double lado2 = Double.parseDouble(IO.readln("Introduce la longitud del segundo lado: "));
  double lado3 = Double.parseDouble(IO.readln("Introduce la longitud del tercer lado: "));

  // Comprobamos si es equilátero, isósceles o escaleno
  if (lado1 == lado2 && lado2 == lado3) {
    IO.println("El triángulo es equilátero");
  } else if (lado1 == lado2 || lado2 == lado3 || lado1 == lado3) {
    IO.println("El triángulo es isósceles");
  } else {
    IO.println("El triángulo es escaleno");
  }

}