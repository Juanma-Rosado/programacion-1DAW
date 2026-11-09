void main() {
  // Creo la constante de PI
  final double PI = 3.1416;

  // Pido el radio
  double radio = Double.parseDouble(IO.readln("Introduce el radio del cono: "));

  // Pido la altura
  double altura = Double.parseDouble(IO.readln("Introduce la altura del cono: "));

  // Calculo e imprimo el volumen del cono
  IO.println("El volumen del cono es " + ((1.0 / 3) * PI * (radio * radio) * altura));
}