void main() {
  // Imprimimos la cabecera
  IO.println("APROBADOS Y SUSPENSOS");
  
  // Solicito las calificaciones de las tres evaluaciones del curso
  double eva1 = Double.parseDouble(IO.readln("Introduce la calificación de la primera evaluación: "));
  double eva2 = Double.parseDouble(IO.readln("Introduce la calificación de la segunda evaluación: "));
  double eva3 = Double.parseDouble(IO.readln("Introduce la calificación de la tercera evaluación: "));

  // Calculamos la media
  double media = (eva1 + eva2 + eva3) / 3;
  
  // Calculamos si esta aprovado o no
  if (media >= 5) {
    IO.println("El alumno ha aprovado con una media de " + media);
  } else {
    IO.println("El alumno ha suspendido con una media de " + media);
  }
}
