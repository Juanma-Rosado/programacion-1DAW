import prog.unidad04.actividad402.ejercicio08.IntervaloTiempo;

/**
 * Prueba IntervaloTiempo
 */
void main() {

  // Cabecera
  IO.println("PROGRAMA DE PRUEBA DE INTERVALOS DE TIEMPO");

  // Solicitamos al usuario los datos de dos intervalos y los creamos
  int horas = Integer.parseInt(IO.readln("Introduzca el número de horas del primer intervalo (positivo): "));
  int minutos = Integer.parseInt(IO.readln("Introduzca el número de minutos del primer intervalo (positivo): "));
  int segundos = Integer.parseInt(IO.readln("Introduzca el número de segundos del primer intervalo (positivo): "));
  IntervaloTiempo intervalo1 = new IntervaloTiempo(horas, minutos, segundos);

  horas = Integer.parseInt(IO.readln("Introduzca el número de horas del segundo intervalo (positivo): "));
  minutos = Integer.parseInt(IO.readln("Introduzca el número de minutos del segundo intervalo (positivo): "));
  segundos = Integer.parseInt(IO.readln("Introduzca el número de segundos del segundo intervalo (positivo): "));
  IntervaloTiempo intervalo2 = new IntervaloTiempo(horas, minutos, segundos);

  // Calculamos la suma y la resta
  IntervaloTiempo suma = intervalo1.suma(intervalo2);
  IntervaloTiempo resta = intervalo1.resta(intervalo2);

  // Muestra los intervalos
  IO.println("Los resultados de las operaciones son");
  IO.println("Suma: " + suma);
  // Si la resta se pudo hacer
  if (resta != null) {
    // Se imprime
    IO.println("Resta: " + resta);
  } else {
    // Se imprime un mensaje
    IO.println("La resta no se pudo realizar porque el segundo intervalo es mayor que el primero");
  }
}
