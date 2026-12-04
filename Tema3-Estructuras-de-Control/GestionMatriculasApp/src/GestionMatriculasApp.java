void main() {
  // Declaramos e inicializamos las constantes
  // Constante que vale 0 (La usaremos para terminar el programa cuando sea una nota inferior a ese valor (0))
  final int TERMINAR_PROGRAMA = 0;

  // Constantes para guardar los limites de notas (nota minima y maxima que puede sacar un alumno)
  final int NOTA_MIN = 0;
  final int NOTA_MAX = 10;

  // Constantes para los rangos de notas
  // RANGO_NOTA_1 -> 5
  final int RANGO_NOTA_1 = 5;
  // RANGO_NOTA_2 -> 7
  final int RANGO_NOTA_2 = 7;
  // RANGO_NOTA_3 -> 9
  final int RANGO_NOTA_3 = 9;

  // Constantes para guardar el % de las becas
  final double BECA_INFERIOR_IGUAL_5 = 0;
  final double BECA_SUPERIOR_5_INFERIOR_IGUAL_7 = 0.10;
  final double BECA_SUPERIOR_7_INFERIOR_IGUAL_9 = 0.25;
  final double BECA_SUPERIOR_9 = 0.40;

  // Constantes para guardar el recargo por material (en euros)
  final double RECARGO_INFERIOR_IGUAL_120 = 30.00;
  final double RECARGO_SUPERIOR_120_INFERIOR_180 = 15.00;
  final double RECARGO_SUPERIOR_IGUAL_180 = 0;

  // Constante para guardar los rangos para el recargo por material (en euros)
  // RANGO_MATERIAL_1 -> 120 €
  final int RANGO_MATERIAL_1 = 120;
  // RANGO_MATERIAL_2 -> 120 €
  final int RANGO_MATERIAL_2 = 180;

  // Imprimimos la cabecera
  IO.println("EXAMEN DE JUAN MANUEL ROSADO TRUJILLO. GESTIÓN DE MATRÍCULAS");

  // Declaramos e inicializamos las variables
  double notaMedia = 1;
  boolean valido = false;
  double importeBaseMatricula = 0;
  double precioConBeca = 0;
  double beca = 0;
  double recargoMaterial = 0;
  double importeFinal = 0;

  do {
    // Solicitamos la nota media hasta que se introduzca una nota media válida
    valido = false;
    while (!valido) {
      try {
        notaMedia = Double.parseDouble(IO.readln("Introduzca la nota media del estudiante (menor que 0 para terminar): "));
        if (notaMedia < TERMINAR_PROGRAMA) {
          break;
        } else if (notaMedia >= NOTA_MIN && notaMedia <= NOTA_MAX) {
          valido = true;
        } else {
          IO.println("El dato introducido no es una nota válida");
        }
      } catch (NumberFormatException e) {
        IO.println("El dato introducido no es una nota válida");
      }
    }

    // Si la nota media es inferior a TERMINAR_PROGRAMA (0) salimos del bucle y terminamos la ejecución
    if (notaMedia < TERMINAR_PROGRAMA) {
      break;
    } else {
      // Solicitamos el importe base de la matricula hasta que se introduzca un importe base de la matrícula válido
      valido = false;
      while (!valido) {
        try {
          importeBaseMatricula = Double.parseDouble(IO.readln("Introduzca el importe base de la matrícula: "));
          if (importeBaseMatricula > 0) {
            valido = true;
          } else {
            IO.println("El dato introducido no es un importe válido");
          }
        } catch (NumberFormatException e) {
          IO.println("El dato introducido no es un importe válido");
        }
      }

      // Calculamos cual es el % de beca correspondiente según la media del estudiante
      if (notaMedia <= RANGO_NOTA_1) {
        beca = BECA_INFERIOR_IGUAL_5;
      } else if (notaMedia > RANGO_NOTA_1 && notaMedia <= RANGO_NOTA_2) {
        beca = BECA_SUPERIOR_5_INFERIOR_IGUAL_7;
      } else if (notaMedia > RANGO_NOTA_2 && notaMedia <= RANGO_NOTA_3) {
        beca = BECA_SUPERIOR_7_INFERIOR_IGUAL_9;
      } else {
        beca = BECA_SUPERIOR_9;
      }
      // Calculamos el precio con beca
      precioConBeca = importeBaseMatricula - (importeBaseMatricula * beca);
      // Imprimimos el precio con beca
      IO.println("El precio con beca es de " + precioConBeca + " euros");

      // Calculamos cual es el recargo por material según el precio con beca
      if (precioConBeca <= RANGO_MATERIAL_1) {
        recargoMaterial = RECARGO_INFERIOR_IGUAL_120;
      } else if (precioConBeca > RANGO_MATERIAL_1 && precioConBeca < RANGO_MATERIAL_2) {
        recargoMaterial = RECARGO_SUPERIOR_120_INFERIOR_180;
      } else {
        recargoMaterial = RECARGO_SUPERIOR_IGUAL_180;
      }
      // Imprimimos el precio del recargo por material
      IO.println("El recargo por material es de " + recargoMaterial + " euros");

      // Calculamos el importeFinal de la matricula (precio incluyendo el recargo)
      importeFinal = precioConBeca + recargoMaterial;
      // Imprimimos el importeFinal
      IO.println("El importe final de la matrícula será de " + importeFinal + " euros");
    }
  } while (notaMedia >= TERMINAR_PROGRAMA);
  // Imprimimos el mensaje final
  IO.println("Fin del programa");
}