void main() {
  // Formula longitud de la circunferencia: L = 2 * pi * radio
  // Formula área del círculo: A = pi * (radio*radio)

  // Creamos la constante de pi
  final double PI = 3.1416;

  // Pedimos el radio de la circunferencia
  double radio = Double.parseDouble(IO.readln("Introduce el radio de la circunferencia: "));

  // Calculamos la longitud
  double longitud = 2 * PI * radio;

  // Calculamos el area
  double area = PI * (radio * radio);

  // Imprimimos los resultados
  IO.println("El radio de la circunferencia es: " + radio);
  IO.println("La longitud de la circunferencia es: " + longitud);
  IO.println("El área de la circunferencia es: " + area);
}