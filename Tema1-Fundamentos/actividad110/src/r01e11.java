void main() {
  // Pido el número de horas trabajadas a la semana
  double horasTrabajadas = Double.parseDouble(IO.readln("Introduce el número de horas trabajadas en la semana: "));

  // Creo la constante del salario por hota
  int SALARIO_POR_HORA = 12;

  // Hago los calculos e imprimo el resultado
  IO.println("Habiendo trabajado " + horasTrabajadas + " horas y siendo el salario por hora de " + SALARIO_POR_HORA
      + "€ tu salario semanal es de " + (horasTrabajadas * SALARIO_POR_HORA) + "€");
}