package clinica;

public class Gato extends Animal implements Vacunable, Asegurable {

    private boolean esEsterilizado;
    private int vacunasAplicadas;
    private String numeroPoliza;

    public Gato(String nombre, int edad, String nombreDueno, boolean esEsterilizado) {
        super(nombre, edad, nombreDueno);
        this.esEsterilizado = esEsterilizado;
        this.vacunasAplicadas = 0;
        this.numeroPoliza = "POLIZA-GATO-" + nombre;
    }

    @Override
    public double calcularCostoConsulta() {
        return 38000;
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
        if (esEsterilizado) {
            return 120000;
        }

        return 200000;
    }

    @Override
    public String obtenerNumeroPoliza() {
        return numeroPoliza;
    }
}