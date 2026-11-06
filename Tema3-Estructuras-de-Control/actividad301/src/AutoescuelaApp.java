void main() {
  // Imprimimos la cabecera
  IO.println("PROGRAMA AUTOESCUELAS");

  // Solicitamos la edad a la persona
  int edad = Integer.parseInt(IO.readln("Introduce la edad de la persona: "));

  // Hacemos los calculos
  if (edad < 14) {
    IO.println("La persona no puede conducir.");
  } else if (edad <= 16) {
    IO.println("La persona puede conducir moticicletas de hasta 125cc.");
  } else if (edad <= 18) {
    IO.println("La persona puede conducir coches ligeros y motocicletas de cilindrada superior a 125cc.");
  } else {
    IO.println("La persona puede conducir cualquier vehiculo");
  }
  
}