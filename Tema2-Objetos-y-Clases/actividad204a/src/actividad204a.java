void main() {
  // a) Crea una nueva cuenta con el identificador 11111.
  CuentaCorriente cuenta = new CuentaCorriente("11111");
  
  // b) Ingresa 1000 euros
  cuenta.ingresar(1000);
  
  // c) Imprime el saldo.
  IO.println("Tu saldo es de: " + cuenta.getSaldo() + "€");
  
  // d) Retira 1100 euros ¿Qué ocurre? ¿Por qué ocurre esto?
  cuenta.retirar(1100);
  //Aparece el mensaje: No se puede retirar 1100.0 ya que el saldo es de sólo 1000.0
  //Ya que no hay suficiente saldo
  
  // e) Imprime el saldo
  IO.println("Tu saldo es de: " + cuenta.getSaldo() + "€");
  
  // f) Retira 900 euros ¿Qué ocurre? ¿Por qué ocurre esto?
  cuenta.retirar(900);
  // Se resta 900 al saldo, porque hay suficiente saldo en la cuenta
  
  // g) Imprime el saldo
  IO.println("Tu saldo es de: " + cuenta.getSaldo() + "€");
  
  // h) Retira 100 euros ¿Qué ocurre? ¿Por qué?
  cuenta.retirar(100);
  // Se restan 100 euros al saldo
  
  // i) Ingresa 350 euros
  cuenta.ingresar(350);
  
  // j) Imprime el saldo
  IO.println("Tu saldo es de: " + cuenta.getSaldo() + "€");
  
  // k) Retira 400 euros ¿Qué ocurre? ¿Por qué?
  cuenta.retirar(400);
  // Aparece el mensaje: No se puede retirar 400.0 ya que el saldo es de sólo 350.0
  // Ya que no hay suficiente saldo
  
  // l) Imprime el saldo y termina
  IO.println("Tu saldo es de: " + cuenta.getSaldo() + "€");
  IO.println("FIN DEL PROGRAMA");
  

}