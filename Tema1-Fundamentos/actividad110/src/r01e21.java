void main() {
  // Creamos la constante de galones a litros
  final double GALONES_A_LITROS = 3.785;

  // Pedimos al usuario los litros producidos
  double litrosProducidos = Double.parseDouble(IO.readln("Introduce los litros de leche producidos en un día: "));

  // Pedimos al usuario el precio por galon
  double precioPorGalon = Double.parseDouble(IO.readln("Introduce el precio por galon: "));

  // Calculamos los litros a galones
  double galones = litrosProducidos / GALONES_A_LITROS;

  // Calculamos cuanto le pagaran
  double paga = galones * precioPorGalon;

  // Imprimimos el resultado
  IO.println("Has producido " + litrosProducidos + "L de leche o " + galones + " galones, por los cuales te pagarán "
      + paga + "€");

}