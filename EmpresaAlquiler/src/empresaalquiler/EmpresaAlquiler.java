package empresaalquiler;

public class EmpresaAlquiler {

  private String nombre;

  private Vehiculo[] vehiculos;
  private int numVehiculos;

  private Cliente[] clientes;
  private int numClientes;

  // Array paralelo: posición i se asocia a vehiculos[i]
  // null => disponible
  // dni => alquilado por ese cliente
  private String[] dniAlquiler;

  public EmpresaAlquiler(String nombre) {
    // TODO:
    // - inicializar nombre
    // - crear arrays: vehiculos[100], clientes[50], dniAlquiler[100]
    // - contadores a 0
    this.nombre = nombre;
    this.vehiculos = new Vehiculo[100];
    this.clientes = new Cliente[50];
    this.dniAlquiler = new String[100];
    this.numVehiculos = 0;
    this.numClientes = 0;

  }

  public String getNombre() {
    // TODO
    return this.nombre;
  }

  public boolean agregarVehiculo(Vehiculo v) {
    // TODO:
    // - v != null
    // - hay hueco
    // - matrícula no repetida
    // - insertar y aumentar numVehiculos
    // - dniAlquiler en esa posición debe quedar null
    if (v == null || numVehiculos >= vehiculos.length) {
      return false;
    }

    if (buscarPorMatricula(v.getMatricula()) != null) {
      return false;
    }

    vehiculos[numVehiculos] = v;
    dniAlquiler[numVehiculos] = null;
    numVehiculos++;
    return true;
  }

  public Vehiculo buscarPorMatricula(String matricula) {
    // TODO:
    // - recorrer vehiculos[0..numVehiculos)
    // - devolver el encontrado o null
    for (int i = 0; i < numVehiculos; i++) {
      if (vehiculos[i].getMatricula().equals(matricula)) {
        return vehiculos[i];
      }
    }
    return null;
  }

  public boolean agregarCliente(Cliente c) {
    // TODO:
    // - c != null
    // - hay hueco
    // - dni no repetido
    // - insertar y aumentar numClientes
    if (c == null || numClientes >= clientes.length) {
      return false;
    }

    if (buscarClientePorDni(c.getDni()) != null) {
      return false;
    }

    clientes[numClientes] = c;
    numClientes++;
    return true;
  }

  public Cliente buscarClientePorDni(String dni) {
    // TODO
    for (int i = 0; i < numClientes; i++) {
      if (clientes[i].getDni().equals(dni)) {
        return clientes[i];
      }
    }
    return null;
  }

  public int contarVehiculosAlquilados() {
    // TODO:
    // - contar vehiculos[i].isAlquilado() en 0..numVehiculos
    int contador = 0;
    for (int i = 0; i < numVehiculos; i++) {
      if (vehiculos[i].isAlquilado()) {
        contador++;
      }
    }
    return contador;
  }

  public int contarVehiculosDisponibles() {
    // TODO:
    // - numVehiculos - contarVehiculosAlquilados()
    return numVehiculos - contarVehiculosAlquilados();

  }

  public boolean alquilarVehiculo(String matricula, String dniCliente) {
    // TODO (flujo recomendado):
    // 1) buscar vehículo y cliente
    // 2) validar existen
    // 3) validar vehículo no esté alquilado
    // 4) validar cliente puedeAlquilar()
    // 5) si cliente.alquilarVehiculo(v) es true:
    //    - registrar dniAlquiler en la posición del vehículo
    //    - devolver true
    Vehiculo v = buscarPorMatricula(matricula);
    Cliente c = buscarClientePorDni(dniCliente);

    if (v == null || c == null) {
      return false;
    }
    if (v.isAlquilado()) {
      return false;
    }
    if (!c.puedeAlquilar()) {
      return false;
    }

    if (c.alquilarVehiculo(v)) {
      int pos = posicionVehiculo(matricula);
      dniAlquiler[pos] = dniCliente;
      return true;
    }

    return false;

  }

  public boolean devolverVehiculo(String matricula, String dniCliente) {
    // TODO (flujo recomendado):
    // 1) buscar vehículo y cliente
    // 2) validar existen
    // 3) validar vehículo está alquilado
    // 4) validar quienTieneElVehiculo(matricula) coincide con dniCliente
    // 5) si cliente.devolverVehiculo(matricula) es true:
    //    - poner dniAlquiler[pos] = null
    //    - devolver true
    Vehiculo v = buscarPorMatricula(matricula);
    Cliente c = buscarClientePorDni(dniCliente);

    if (v == null || c == null) {
      return false;
    }
    if (!v.isAlquilado()) {
      return false;
    }
    if (!dniCliente.equals(quienTieneElVehiculo(matricula))) {
      return false;
    }

    if (c.devolverVehiculo(matricula)) {
      int pos = posicionVehiculo(matricula);
      dniAlquiler[pos] = null;
      return true;
    }

    return false;

  }

  public String quienTieneElVehiculo(String matricula) {
    // TODO:
    // - localizar el índice del vehículo
    // - devolver dniAlquiler[i] (puede ser null)
    int pos = posicionVehiculo(matricula);
    if (pos == -1) {
      return null;
    }
    return dniAlquiler[pos];
  }

  public int contarAlquileresDeCliente(String dniCliente) {
    // TODO:
    // - si cliente no existe => -1
    // - si existe => cliente.getNumAlquilados()
    Cliente c = buscarClientePorDni(dniCliente);
    if (c == null) {
      return -1;
    }
    return c.getNumAlquilados();
  }

  public void mostrarVehiculos() {
    // TODO:
    // - listar todos los vehículos
    // - incluir estado y, si está alquilado, dni asociado
    for (int i = 0; i < numVehiculos; i++) {
      vehiculos[i].mostrar();
      if (vehiculos[i].isAlquilado()) {
        System.out.println("Alquilado por DNI: " + dniAlquiler[i]);
      }
      System.out.println();
    }
  }

  public void mostrarClientes() {
    // TODO:
    // - listar todos los clientes y su numAlquilados
    for (int i = 0; i < numClientes; i++) {
      System.out.println(clientes[i].getNombre() + " - Alquileres: " + clientes[i].getNumAlquilados()
      );
    }
  }

  public void mostrarAlquileresDeCliente(String dniCliente) {
    // TODO:
    // - si no existe cliente, mostrar aviso
    // - si existe, listar los vehículos alquilados por ese cliente
    Cliente c = buscarClientePorDni(dniCliente);
    if (c == null) {
      System.out.println("Cliente no existe");
      return;
    }
    c.mostrar();
  }

  // Método auxiliar (recomendado, opcional)
  private int posicionVehiculo(String matricula) {
    // TODO:
    // - devolver índice o -1
    for (int i = 0; i < numVehiculos; i++) {
      if (vehiculos[i].getMatricula().equals(matricula)) {
        return i;
      }
    }
    return -1;
  }
}
