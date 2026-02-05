package empresaalquiler;

public class Vehiculo {

  private String matricula;
  private String marca;
  private String modelo;
  private boolean alquilado;

  public Vehiculo(String matricula, String marca, String modelo) {
    // TODO: inicializar atributos.
    // alquilado debe empezar en false.
    this.matricula = matricula;
    this.marca = marca;
    this.modelo = modelo;
    this.alquilado = false;
  }

  public String getMatricula() {
    // TODO
    return this.matricula;
  }

  public String getMarca() {
    // TODO
    return this.marca;
  }

  public String getModelo() {
    // TODO
    return this.modelo;
  }

  public boolean isAlquilado() {
    // TODO
    return this.alquilado;
  }

  public boolean alquilar() {
    // TODO:
    // - Si ya está alquilado => false.
    // - Si no, poner alquilado=true y devolver true.
    if (this.alquilado) {
      return false;
    } else {
      this.alquilado = true;
      return true;
    }
  }

  public boolean devolver() {
    // TODO:
    // - Si no está alquilado => false.
    // - Si lo está, poner alquilado=false y devolver true.
    if (!this.alquilado) {
      return false;
    } else {
      this.alquilado = false;
      return true;
    }
  }

  public void mostrar() {
    // TODO:
    // Imprimir matricula, marca, modelo y estado (alquilado/disponible).
    System.out.println("Matrícula: " + this.matricula);
    System.out.println("Marca: " + this.marca);
    System.out.println("Modelo: " + this.modelo);
    System.out.println("Estado: " + (this.alquilado ? "Alquilado" : "Disponible"));
  }
}
