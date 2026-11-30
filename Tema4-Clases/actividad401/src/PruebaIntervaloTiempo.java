
// Importamos la clase
import prog.unidad04.atributos.ejercicio05.IntervaloTiempo;

void main() {
  // Imprimimos la cabecera
  IO.println("PROGRAMA DE MANEJO DE INTERVALOS DE TIEMPO");

  // Solicitamos la cantidad de intervalos a crear
  boolean correcto = false;
  int cantidadIntervalos = 0;
  while (!correcto) {
    try {
      cantidadIntervalos = Integer.parseInt(IO.readln("Introduzca la cantidad de intervalos a crear (1 o más): "));
      if (cantidadIntervalos >= 1) {
        correcto = true;
      } else {
        IO.println("Error. La cantidad de intervalos debe ser igual o mayor a 1.");
      }
    } catch (NumberFormatException e) {
      IO.println("Error. Introduce una cantidad de intervalos válida.");
    }
  }

  // Bucle for recorriendo el número de intervalos
  for (int i = 1; i <= cantidadIntervalos; i++) {
    // Creamos el intervalo
    IntervaloTiempo intervalo = new IntervaloTiempo();

    // Solicitamos la cantidad de horas del intervalo
    correcto = false;
    while (!correcto) {
      try {
        intervalo.horas = Integer.parseInt(IO.readln("Introduce la cantidad de horas del intervalo " + i + " (Mayor o igual a cero): "));
        if (intervalo.horas >= 0) {
          correcto = true;
        } else {
          IO.println("Error. El número de horas debe ser mayor o igual a 0.");
        }
      } catch (NumberFormatException e) {
        IO.println("Error. Introduce un número de horas válido.");
      }
    }

    // Solicitamos la cantidad de minutos del intervalo
    correcto = false;
    while (!correcto) {
      try {
        intervalo.minutos = Integer.parseInt(IO.readln("Introduce la cantidad de minutos del intervalo " + i + " (0-59): "));
        if (intervalo.minutos >= 0 && intervalo.minutos <= 59) {
          correcto = true;
        } else {
          IO.println("Error. El número de minutos no está en el intervalo 0-59.");
        }
      } catch (NumberFormatException e) {
        IO.println("Error. Introduce un número de minutos válido.");
      }
    }

    // Solicitamos la cantidad de segundos del intervalo
    correcto = false;
    while (!correcto) {
      try {
        intervalo.segundos = Integer.parseInt(IO.readln("Introduce la cantidad de segundos del intervalo " + i + " (0-59): "));
        if (intervalo.segundos >= 0 && intervalo.segundos <= 59) {
          correcto = true;
        } else {
          IO.println("Error. El número de segundos no está en el intervalo 0-59.");
        }
      } catch (NumberFormatException e) {
        IO.println("Error. Introduce un número de segundos válido.");
      }
    }

    // Imprimimos los resultados
    IO.println("Datos del Intervalo " + i);
    IO.println("Horas: " + intervalo.horas);
    IO.println("Minutos: " + intervalo.minutos);
    IO.println("Segundos: " + intervalo.segundos);
  }
}