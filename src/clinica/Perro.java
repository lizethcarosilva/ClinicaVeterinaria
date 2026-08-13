package clinica;

public class Perro extends Animal implements Vacunable, Asegurable {

    private String raza;
    private int vacunasAplicadas;
    private String numeroPoliza;

    public Perro(String nombre, int edad, String nombreDueno, String raza) {
        super(nombre, edad, nombreDueno);
        this.raza = raza;
        this.vacunasAplicadas = 0;
        this.numeroPoliza = "POLIZA-PERRO-" + nombre;
    }

    @Override
    public double calcularCostoConsulta() {
        return 45000 + (3000 * edad);
    }

    @Override
    public void registrarVacuna(String nombre) {
        vacunasAplicadas++;
        System.out.println("Vacuna registrada para " + this.nombre + ": " + nombre);
    }

    @Override
    public int getVacunasAplicadas() {
        return vacunasAplicadas;
    }

    @Override
    public double calcularPrimaSeguro() {
        return 80000 * edad;
    }

    @Override
    public String obtenerNumeroPoliza() {
        return numeroPoliza;
    }
}