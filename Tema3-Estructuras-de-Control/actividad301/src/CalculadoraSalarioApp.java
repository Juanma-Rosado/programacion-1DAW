void main() {
  // Constantes
  final int HORA_NORMAL = 16;
  final int HORA_EXTRA = 20;
  final int HORAS_MAX_SEMANA = 40;
  
  // Imprimimos la cabecera
  IO.println("PROGRAMA CALCULADOR DE SALARIOS");
  
  // Solicitamos las horas trabajadas
  double horasTrabajadas = Double.parseDouble(IO.readln("Introduce las horas trabajadas esta semana: "));
  
  // Hacemos los calculos
  double horasNormales;
  double horasExtras;
  
  if (horasTrabajadas <= HORAS_MAX_SEMANA) {
    horasNormales = horasTrabajadas;
    horasExtras = 0;
  } else {
    horasNormales = HORAS_MAX_SEMANA;
    horasExtras = horasTrabajadas - HORAS_MAX_SEMANA;
  }
  
  double salario = horasNormales * HORA_NORMAL + horasExtras * HORA_EXTRA;

  // Imprimimos los resultados
  IO.println("El salario por trabajar " + horasTrabajadas + " horas normales y " + horasExtras + " horas extra es de " + salario + "€");
}