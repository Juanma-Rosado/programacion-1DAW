package prog.unidad04.actividad402.ejercicio01;

public class Pizza {
  // Tamaños
  public static final String TAMANYO_MEDIANA = "mediana";
  public static final String TAMANYO_FAMILIAR = "familiar";

  // Tipos
  public static final String TIPO_MARGARITA = "margarita";
  public static final String TIPO_CUATRO_QUESOS = "cuatro quesos";
  public static final String TIPO_FUNGHI = "funghi";

  // Estados
  public static final String ESTADO_PEDIDA = "pedida";
  public static final String ESTADO_SERVIDA = "servida";

  // Pizzas creadas y servidas
  private static int pizzasCreadas;
  private static int pizzasServidas;

  // Inicializamos
  private String tamanyo;
  private String tipo;
  private String estado;

  // Constructor
  public Pizza(String tamanyo, String tipo) {
    // Declaracion e inicialización de variable
    boolean correcto = true;

    this.estado = ESTADO_PEDIDA;

    // Verificamos el tamaño
    if (tamanyo.equals(TAMANYO_MEDIANA) || tamanyo.equals(TAMANYO_FAMILIAR)) {
      this.tamanyo = tamanyo;
    } else {
      IO.println("El parámetro tamanyo no es correcto. Debe ser uno de \"mediana\" o \"familiar\"");
      correcto = false;
    }

    // Verificamos el tipo
    if (tipo.equals(TIPO_MARGARITA) || tipo.equals(TIPO_CUATRO_QUESOS) || tipo.equals(TIPO_FUNGHI)) {
      this.tipo = tipo;
    } else {
      IO.println("El parámetro tipo no es correcto. Debe ser uno de \"margarita\", \"cuatro quesos\" o \"funghi\"");
      correcto = false;
    }

    if (correcto) {
      pizzasCreadas++;
    }
  }

  // Getters
  // Tamaño
  public String getTamanyo() {
    return tamanyo;
  }

  // Tipo
  public String getTipo() {
    return tipo;
  }

  // Estado
  public String getEstado() {
    return estado;
  }

  // Pizzas Creadas
  public static int getPizzasCreadas() {
    return pizzasCreadas;
  }

  // Pizzas Servidas
  public static int getPizzasServidas() {
    return pizzasServidas;
  }

}
