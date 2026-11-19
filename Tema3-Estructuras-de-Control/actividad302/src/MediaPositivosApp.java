void main() {
  // Imprimimos la cabecera
  IO.println("CÁLCULO DE LA MEDIA");

  // Inicializamos los valores
  double num;
  double suma = 0;
  int contador = 0;

  // Bucle
  do {
    num = Double.parseDouble(IO.readln("Introduce un número real positivo o cero (negativo para terminar): "));
    if (num >= 0) {
      suma += num;
      contador++;
    }
  } while (num >= 0);

  double media = (contador > 0) ? suma / contador : 0;
  IO.println("La media de los " + contador + " números introducidos vale " + media);
}