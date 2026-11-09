void main() {
  // Pedimos la nota del primer examen
  double nota1 = Double.parseDouble(IO.readln("Introduce la nota de tu primer examen: "));

  // Pedimos la nota media que le gustaria sacar
  double mediaDeseada = Double.parseDouble(IO.readln("¿Qué nota media quieres sacar?: "));

  // Calculamos la nota necesaria en el segundo examen
  double notaNecesaria = (mediaDeseada * 2) - nota1;

  // Imprimimos el resultado
  IO.println(
      "Para tener un " + mediaDeseada + " de media. necesitas sacar un " + notaNecesaria + " en el segundo examen");
}