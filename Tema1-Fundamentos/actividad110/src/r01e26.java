void main() {
  // Pedimos la nota de la primera evaluacion
  double notaPrimeraEvaluacion = Double.parseDouble(IO.readln("Introduce tu nota de la primera evaluación: "));

  // Pedimos la nota de la segunda evaluacion
  double notaSegundaEvaluacion = Double.parseDouble(IO.readln("Introduce tu nota de la segunda evaluación: "));

  // Pedimos la nota de la tercera evaluacion
  double notaTerceraEvaluacion = Double.parseDouble(IO.readln("Introduce tu nota de la tercera evaluación: "));

  // Calculamos la media del curso
  double mediaCurso = (notaPrimeraEvaluacion + notaSegundaEvaluacion + notaTerceraEvaluacion) / 3;

  // Creamos la variable boleana para ver si esta aprobado o no
  boolean aprobado = mediaCurso >= 5;

  // Imprimimos el resultado
  IO.println("¿Alumno aprobado?: " + aprobado);
}