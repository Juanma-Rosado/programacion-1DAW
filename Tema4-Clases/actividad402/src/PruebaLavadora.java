import prog.unidad04.actividad402.ejercicio04.Lavadora;

void main() {

  // Cabecera
  IO.println("LAVADORAS");

  // Creamos una por defecto, otra con pocos y otra con muchos parámetros
  Lavadora lavadora1 = new Lavadora();
  Lavadora lavadora2 = new Lavadora(500, 25);
  Lavadora lavadora3 = new Lavadora(650, "rojo", 'A', 75, 8);

  // Imprimimos las tres lavadoras
  IO.println("Imprimimos las tres lavadoras");
  String caracteristicasLavadora = "Precio Base: " + lavadora1.getPrecioBase() + ", Color: " +
      lavadora1.getColor() + ", Consumo Energético: " + lavadora1.getConsumoEnergetico() +
      ", Peso: " + lavadora1.getPeso() + ", Carga Máxima: " + lavadora1.getCarga(); 
  IO.println(caracteristicasLavadora);
  caracteristicasLavadora = "Precio Base: " + lavadora2.getPrecioBase() + ", Color: " +
      lavadora2.getColor() + ", Consumo Energético: " + lavadora2.getConsumoEnergetico() +
      ", Peso: " + lavadora2.getPeso() + ", Carga Máxima: " + lavadora2.getCarga(); 
  IO.println(caracteristicasLavadora);
  caracteristicasLavadora = "Precio Base: " + lavadora3.getPrecioBase() + ", Color: " +
      lavadora3.getColor() + ", Consumo Energético: " + lavadora3.getConsumoEnergetico() +
      ", Peso: " + lavadora3.getPeso() + ", Carga Máxima: " + lavadora3.getCarga(); 
  IO.println(caracteristicasLavadora);

  // Imprimimos los precios finales de las tres lavadoras
  IO.println("Imprimimos los precios finales de las tres lavadoras");
  IO.println("Precio Lavadora 1 = " + lavadora1.getPrecioFinal());
  IO.println("Precio Lavadora 2 = " + lavadora2.getPrecioFinal());
  IO.println("Precio Lavadora 3 = " + lavadora3.getPrecioFinal());
}
