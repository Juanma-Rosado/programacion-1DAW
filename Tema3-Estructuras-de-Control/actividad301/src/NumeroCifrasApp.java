void main() {
  // Imprimimos la cabecera
  IO.println("CIFRAS DE UN NÚMERO");

  // Solicitamos un número entero y después lo pasamos a string
  int num = Integer.parseInt(IO.readln("Introduce un número entero y te diré cuantas cifras tiene: "));
  String numStr = String.valueOf(num);

  // Calculamos el número de caracteres
  int numCaracteres = numStr.length();

  // if else
  if (numCaracteres >= 1) {
    if (numCaracteres == 1) {
      IO.println("El número " + num + " tiene una cifra");
    } else if (numCaracteres == 2) {
      IO.println("El número " + num + " tiene dos cifras");
    } else if (numCaracteres == 3) {
      IO.println("El número " + num + " tiene tres cifras");
    } else {
      IO.println("El número " + num + " tiene más de tres cifras");
    }
  }

}