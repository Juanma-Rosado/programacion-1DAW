void main() {
  // Creamos las constantes
  final int PUNTUACION_A = 800;
  final double INGRESOS_A = 5000;
  final int ANTIGUEDAD_A = 5;
  final double LIMITE_A = 100000;

  final int PUNTUACION_B = 700;
  final double INGRESOS_B = 3000;
  final double LIMITE_B = 50000;

  final int PUNTUACION_C = 600;
  final double INGRESOS_C = 2000;
  final double LIMITE_C = 20000;

  final double RATIO_MAX = 0.4;
  final int MESES = 12;
  final int ANTIGUEDAD_MIN = 1;
  final double LIMITE_SIN_ANTIGUEDAD = 10000;
  final double LIMITE_CERO = 0;

  // Imprimimos la cabecera
  IO.println("EVALUACIÓN DE SOLICITUD DE PRÉSTAMO");

  // Solicitamos la puntuacion
  int puntuacion = Integer.parseInt(IO.readln("Introduce la puntuación (300-850): "));

  // Solicitamos los ingresos mensuales
  double ingresos = Double.parseDouble(IO.readln("Introduce los ingresos mensuales (€): "));

  // Solicitamos la antiguedad laboral en años
  int antiguedad = Integer.parseInt(IO.readln("Introduce la antigüedad laboral (años): "));

  // Solicitamos las deudas existentes en euros
  double deudas = Double.parseDouble(IO.readln("Introduce las deudas existentes (€): "));

  // Solicitamos la cantidad solicitada
  double cantidadSolicitada = Double.parseDouble(IO.readln("Introduce la cantidad solicitada (€): "));

  // Calculamos el ratio
  double ratio = (deudas + cantidadSolicitada) / (ingresos * MESES);

  // Calculamos el grupo inicial
  String grupo;

  if (puntuacion >= PUNTUACION_A && ingresos > INGRESOS_A && antiguedad > ANTIGUEDAD_A) {
    grupo = (ratio > RATIO_MAX) ? "B" : "A";
  } else if (puntuacion >= PUNTUACION_B && ingresos > INGRESOS_B) {
    grupo = (ratio > RATIO_MAX) ? "C" : "B";
  } else if (puntuacion >= PUNTUACION_C && ingresos > INGRESOS_C) {
    grupo = (ratio > RATIO_MAX) ? "D" : "C";
  } else {
    grupo = "D";
  }

  double limite;
  switch (grupo) {
    case "A":
      limite = LIMITE_A;
      break;
    case "B":
      limite = LIMITE_B;
      break;
    case "C":
      limite = LIMITE_C;
      break;
    default:
      limite = LIMITE_CERO;
      break;
  }

  if (antiguedad < ANTIGUEDAD_MIN && limite > LIMITE_SIN_ANTIGUEDAD) {
    limite = LIMITE_SIN_ANTIGUEDAD;
  }

  boolean concedido;
  if (cantidadSolicitada <= limite) {
    concedido = true;
  } else {
    concedido = false;
  }

  if (concedido) {
    IO.println("Préstamo CONCEDIDO. Importe máximo que puede solicitar: " + limite + "€");
  } else {
    IO.println("Préstamo DENEGADO. Importe máximo que puede solicitar: " + limite + "€");
  }

}