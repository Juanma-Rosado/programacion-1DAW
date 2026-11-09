void main() {
  // Pedimos el lado A
  double ladoA = Double.parseDouble(IO.readln("Introduce la longitud del lado A: "));

  // Pedimos el lado B
  double ladoB = Double.parseDouble(IO.readln("Introduce la longitud del lado B: "));

  // Pedimos el lado C
  double ladoC = Double.parseDouble(IO.readln("Introduce la longitud del lado C: "));

  // Calculamos el area del rectangulo
  double areaRectangulo = ladoB * ladoC;

  // Calculamos el area del triangulo
  double areaTriangulo = (ladoB * (ladoA - ladoC)) / 2;

  // Calculamos el area del terreno
  double areaTerreno = areaRectangulo + areaTriangulo;

  // Imprimimos el resultado
  IO.println("El area del terreno es " + areaTerreno);
}