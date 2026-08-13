package clinica;

public class Main {

    public static void main(String[] args) {

        Perro perro = new Perro(
                "Max",
                5,
                "Carlos",
                "Labrador"
        );

        Gato gato = new Gato(
                "Luna",
                3,
                "Ana",
                true
        );

        Ave ave = new Ave(
                "Piolín",
                2,
                "Laura",
                300
        );

        perro.imprimirFicha();
        gato.imprimirFicha();
        ave.imprimirFicha();

        System.out.println("**************************************");
        /*
        Animal[] animales = {
                perro,
                gato,
                ave
        };
        */

        Animal[] animales = {
                perro,
                gato,
                ave,
                new Conejo("Bunny", 2, "Pedro")
        };

        for (Animal animal : animales) {
            animal.imprimirFicha();
        }

        System.out.println("**************************************");

        perro.registrarVacuna("Rabia");
        perro.registrarVacuna("Parvovirus");

        gato.registrarVacuna("Triple Felina");

        System.out.println(
                "Vacunas de Max: "
                        + perro.getVacunasAplicadas()
        );

        System.out.println(
                "Vacunas de Luna: "
                        + gato.getVacunasAplicadas()
        );

        System.out.println("**************************************");
        Clinica clinica = new Clinica(
                "VetCare",
                "Calle 10 #20-30"
        );

        Asegurable[] asegurables = {
                perro,
                gato,
                clinica
        };



        for (Asegurable asegurablesActual : asegurables) {

            System.out.println(
                    "Póliza: "
                            + asegurablesActual.obtenerNumeroPoliza()
            );

            System.out.println(
                    "Prima anual: $"
                            + asegurablesActual.calcularPrimaSeguro()
            );

            System.out.println();
        }


        System.out.println("**************************************");


    }


}

