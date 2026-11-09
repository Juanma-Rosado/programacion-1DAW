void main() {
  // Pedimos la duración de la llamada
  double duracionLlamada = Double.parseDouble(IO.readln("Introduce la duración de la llamada en minutos: "));

  // Pedimos el coste de establecimiento de la llamada
  double costeEstablecimientoLlamada = Double
      .parseDouble(IO.readln("Introduce el coste de establecimiento de la llamada en euros: "));

  // Pedimos el coste por minuto de la llamada
  double costeMinutoLlamada = Double.parseDouble(IO.readln("Introduce el coste por minuto de la llamada: "));

  // Calculamos el costo total de la llamada
  double costeTotal = duracionLlamada * costeMinutoLlamada + costeEstablecimientoLlamada;

  // Imprimimos el resultado
  IO.println("El coste total de la llamada será de: " + costeTotal + "€");

}