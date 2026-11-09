void main() {
  // Creo las constantes de el % que recibe cada departamento
  final double PORCENTAJE_GINECOLOGIA = 0.4;
  final double PORCENTAJE_TRAUMATOLOGIA = 0.35;
  final double PORCENTAJE_PEDIATRIA = 0.25;

  // Pido el presupuesto anual del hospital
  double presupuestoAnual = Double.parseDouble(IO.readln("¿Cuál es el presupuesto anual del hospital?: "));

  // Calculamos los porcentajes
  // Ginecologia
  double presupuestoGinecologia = presupuestoAnual * PORCENTAJE_GINECOLOGIA;
  // Traumatologia
  double presupuestoTraumatologia = presupuestoAnual * PORCENTAJE_TRAUMATOLOGIA;
  // Pediatria
  double presupuestoPediatria = presupuestoAnual * PORCENTAJE_PEDIATRIA;

  // Imprimimos los resultados
  IO.println("Los presupuestos anuales para cada departamento del hospital son:");
  IO.println("Presupuesto Ginecología: " + presupuestoGinecologia + "€");
  IO.println("Presupuesto Traumatología: " + presupuestoTraumatologia + "€");
  IO.println("Presupuesto Pediatría: " + presupuestoPediatria + "€");
}