void main() {
  // Constantes
  final int APROBADO = 5;
  final int MEJORAR = 3;
  final int EXCELENTE = 7;
  final double NUMERO_ASIGNATURAS = 3;

  // Imprimimos la cabecera
  IO.println("CALIFICACIÓN GLOBAL");

  // Solicitamos las calificaciones
  int matematicas = Integer.parseInt(IO.readln("Introduce la calificación de Matemáticas(0-10): "));
  int lengua = Integer.parseInt(IO.readln("Introduce la calificación de Lengua(0-10): "));
  int ingles = Integer.parseInt(IO.readln("Introduce la calificación de Inglés(0-10): "));

  // calculamos la media
  double media = (matematicas + lengua + ingles) / NUMERO_ASIGNATURAS;

  if (matematicas < MEJORAR || lengua < MEJORAR || ingles < MEJORAR) {
    IO.println("Necesita mejorar urgentemente");
  } else if (media >= EXCELENTE && matematicas >= APROBADO && lengua >= APROBADO && ingles >= APROBADO) {
    IO.println("Excelente");
  } else if (matematicas >= APROBADO && lengua >= APROBADO && ingles >= APROBADO) {
    IO.println("Aprobado");
  } else {
    IO.println("No superado");
  }
}