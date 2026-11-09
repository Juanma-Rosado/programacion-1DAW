void main() {
  // Creo las constantes
  final double PESO_UNIDADES = 0.55;
  final double PESO_EXAMEN = 0.30;
  final double PESO_TRABAJO = 0.15;

  // Pido las notas de las 3 unidades
  double notaUnidad1 = Double.parseDouble(IO.readln("¿Cual es tu nota en la unidad 1?: "));
  double notaUnidad2 = Double.parseDouble(IO.readln("¿Cual es tu nota en la unidad 2?: "));
  double notaUnidad3 = Double.parseDouble(IO.readln("¿Cual es tu nota en la unidad 3?: "));

  // Pido la nota del examen final del trimestre
  double notaExamenFinal = Double.parseDouble(IO.readln("¿Cual es tu nota en el examen final?: "));

  // Pido la nota del trabajo expuesto en clase
  double notaTrabajo = Double.parseDouble(IO.readln("¿Cual es tu nota en el trabajo expuesto en clase?: "));

  // Calculo el promedio de las unidades
  double promedioUnidades = (notaUnidad1 + notaUnidad2 + notaUnidad3) / 3;

  // Calculamos la nota final
  double notaFinal = (promedioUnidades * PESO_UNIDADES) + (notaExamenFinal * PESO_EXAMEN)
      + (notaTrabajo * PESO_TRABAJO);

  // Imprimimos el resultado
  IO.println("Teniendo en cuenta tus notas, tu nota final es: " + notaFinal);

}