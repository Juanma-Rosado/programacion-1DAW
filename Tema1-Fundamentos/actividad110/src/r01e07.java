void main() {
  // Creo la constante VALOR_PESETA, la cual guarda el equivalente de un euro en
  // pesetas
  double VALOR_PESETA = 166.386;

  // Pido al usuario la cantidad de euros que quiere pasar a pesetas
  double euros = Double.parseDouble(IO.readln("Introduce la cantidad de euros que quieres pasar a pesetas: "));

  // Imprimo el calculo
  IO.println("Cantidad en pesetas " + (VALOR_PESETA * euros));
}