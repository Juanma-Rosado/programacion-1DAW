void main() {
  // Creo la constante de la equivalencia entre MB y KB
  final double MB_A_KB = 1.024;

  // Pido al usuario la cantidad de MB
  double mb = Double.parseDouble(IO.readln("Introduce los MB que quieres pasar a KB: "));

  // Imprimo el resultado
  IO.println(mb + "MB son " + (MB_A_KB * mb) + "KB");

}