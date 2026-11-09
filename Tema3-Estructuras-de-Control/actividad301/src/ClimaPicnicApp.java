void main() {
  // Creamos las constantes
  final double TEMPERATURA_MIN = 18;
  final double TEMPERATURA_MAX = 28;
  final double VIENTO_MAX = 30;
  
  // Imprimimos la cabecera
  IO.println("CALCULADORA DE CLIMA PARA PICNIC");

  // Solicitamos la temperatura, si esta lloviendo ahora y la velocidad del viento
  double temperatura = Double.parseDouble(IO.readln("Introduzca la temperatura actual: "));
  String lloviendo = IO.readln("¿Está lloviendo ahora?(s/n): ");
  double viento = Double.parseDouble(IO.readln("Introduzca la velocidad del viento actual: "));

  if (temperatura >= TEMPERATURA_MIN && temperatura <= TEMPERATURA_MAX && lloviendo.equalsIgnoreCase("n") && viento <= VIENTO_MAX) {
    IO.println("Hoy es buen dia para ir de picnic");
  } else {
    IO.println("Hoy NO es buen dia para ir de picnic");
  }

}