package empresaalquiler;

public class Cliente {

  private String dni;
  private String nombre;

  private Vehiculo[] alquilados;
  private int numAlquilados;

  public Cliente(String dni, String nombre) {
    // TODO:
    // - inicializar dni y nombre
    // - crear alquilados con tamaño 2 (límite de alquileres)
    // - numAlquilados = 0
    this.dni = dni;
    this.nombre = nombre;
    this.alquilados = new Vehiculo[2]; // máximo 2 vehículos
    this.numAlquilados = 0;
  }

  public String getDni() {
    // TODO
    return this.dni;
  }

  public String getNombre() {
    // TODO
    return this.nombre;
  }

  public int getNumAlquilados() {
    // TODO
    return this.numAlquilados;
  }

  public boolean puedeAlquilar() {
    // TODO: numAlquilados < alquilados.length
    return this.numAlquilados < this.alquilados.length;
  }

  public boolean tieneVehiculo(String matricula) {
    // TODO:
    // - recorrer alquilados hasta numAlquilados
    // - comparar matricula
    for (int i = 0; i < numAlquilados; i++) {
      if (alquilados[i].getMatricula().equals(matricula)) {
        return true;
      }
    }
    return false;
  }

  public boolean alquilarVehiculo(Vehiculo v) {
    // TODO:
    // Validaciones mínimas:
    // 1) v != null
    // 2) puedeAlquilar()
    // 3) no lo tiene ya (por matrícula)
    // 4) v no está alquilado
    // Acción:
    // - llamar v.alquilar()
    // - guardarlo en alquilados[numAlquilados]
    // - numAlquilados++
    if (v == null) {
      return false;
    }

    if (!puedeAlquilar()) {
      return false;
    }

    if (tieneVehiculo(v.getMatricula())) {
      return false;
    }

    if (v.isAlquilado()) {
      return false;
    }

    // Alquiler correcto
    v.alquilar();
    alquilados[numAlquilados] = v;
    numAlquilados++;

    return true;
  }

  public boolean devolverVehiculo(String matricula) {
    // TODO:
    // - buscar vehículo por matrícula en alquilados[0..numAlquilados)
    // - si existe: llamar devolver(), compactar array (sin huecos), numAlquilados--, true
    // - si no existe: false
    for (int i = 0; i < numAlquilados; i++) {
      if (alquilados[i].getMatricula().equals(matricula)) {

        // Devolver vehículo
        alquilados[i].devolver();

        // Compactar array (sin huecos)
        for (int j = i; j < numAlquilados - 1; j++) {
          alquilados[j] = alquilados[j + 1];
        }

        alquilados[numAlquilados - 1] = null;
        numAlquilados--;

        return true;
      }
    }
    return false;
  }

  public void mostrar() {
    // TODO:
    // imprimir dni, nombre, numAlquilados y listar matrículas alquiladas.
    System.out.println("DNI: " + dni);
    System.out.println("Nombre: " + nombre);
    System.out.println("Número de vehículos alquilados: " + numAlquilados);

    if (numAlquilados == 0) {
      System.out.println("No tiene vehículos alquilados.");
    } else {
      System.out.println("Vehículos alquilados:");
      for (int i = 0; i < numAlquilados; i++) {
        System.out.println("- Matrícula: " + alquilados[i].getMatricula() + ", Modelo: " + alquilados[i].getModelo());
      }
    }
  }
}
