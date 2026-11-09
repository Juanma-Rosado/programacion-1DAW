void main() {
  // Constantes
  final int APROBADO = 5;

  // Imprimimos la cabecera
  IO.println("PROMOCIONA O NO PROMOCIONA");

  // Solicitamos las calificaciones de Matemáticas y Lengua
  double matematicas = Double.parseDouble(IO.readln("Introduce la calificación de Matemáticas: "));
  double lengua = Double.parseDouble(IO.readln("Introduce la calificación de Lengua: "));

  // if else
  if (matematicas < APROBADO && lengua < APROBADO) {
    IO.println("El alumno repite con dos asignaturas suspensas");
  } else if (matematicas < APROBADO || lengua < APROBADO) {
    IO.println("El alumno promociona con una asignatura pendiente");
  } else {
    IO.println("El alumno promociona sin ninguna asignatura pendiente");
  }

}