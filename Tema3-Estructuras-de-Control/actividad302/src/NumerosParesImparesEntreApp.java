void main() {
  // Imprimimos la cabecera
  IO.println("PARES O IMPARES EN UN INTERVALO");

  int numInicio;
  int numFin;
  do {
    // Solicitamos el número de inicio y fin
    numInicio = Integer.parseInt(IO.readln("Introduce el número de comienzo del intervalo: "));
    numFin = Integer.parseInt(IO.readln("Introduce el número de fin del intervalo: "));
    if (numInicio > numFin) {
      IO.println("Error. El número de inicio (" + numInicio + ") debe ser menor o igual al de final (" + numFin + "). Inténtelo de nuevo.");
    }
  } while (numInicio > numFin);

  for (int i = numInicio; i <= numFin; i++) {
    String parImpar = (i % 2 == 0) ? "par" : "impar";
    IO.println("El número " + i + " es " + parImpar);
  }

}