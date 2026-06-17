package Excepciones;
import java.util.*;

/**
 * Esta clase denominada EquipoMaratonProgramacion modela un
 * equipo de programadores que participará en una maratón de
 * programación. Un equipo cuenta con un nombre, la universidad
 * a la que pertenece, el lenguaje de programación que utilizará en la
 * competición, el número de programadores y un array de
 * programadores que conforman el equipo.
 * @version 1.2/2020
 */
public class EquipoMaratonProgramacion {
    /* Atributo que define el nombre del equipo de la maratón de
        programación */
    String nombreEquipo;
    /* Atributo que define el nombre de la universidad a la que
        pertenece el equipo de la maratón de programación */
    String universidad;
    /* Atributo que define el lenguaje de programación utilizado por el
        equipo de la maratón de programación */
    String lenguajeProgramacion;
    /* Atributo que define los programadores que conforman el equipo
        de la maratón de programación */
    Programador[] programadores;
    /* Atributo que define el tamaño del equipo de la maratón de
        programación */
    int tamanoEquipo;

    /**
     * Constructor de la clase EquipoMaratonProgramacion
     * @param nombreEquipo Parámetro que define el nombre del equipo
     * @param universidad Parámetro que define la universidad a la que
     * pertenece el equipo
     * @param lenguajeProgramacion Parámetro que define el lenguaje
     * de programación que utilizará el equipo
     */
    EquipoMaratonProgramacion(String nombreEquipo, String universidad,
            String lenguajeProgramacion) {
        this.nombreEquipo = nombreEquipo;
        this.universidad = universidad;
        this.lenguajeProgramacion = lenguajeProgramacion;
        this.programadores = new Programador[3]; /* Crea un array de 3
            programadores como máximo */
        this.tamanoEquipo = 0;
    }

    /**
     * Método que determina si el array de programadores
     * está completo
     * @return true si el equipo está completo, false en caso contrario
     */
    boolean existeNivel() {
        return tamanoEquipo == programadores.length;
    }

    /**
     * Método que permite añadir un programador al array de
     * programadores
     * @param programador Parámetro que define el programador que
     * se agrega al array de programadores
     * @throws Exception Lanzada cuando el equipo está completo
     */
    void anadir(Programador programador) throws Exception {
        if (existeNivel()) {
            throw new Exception("El equipo está completo. No puedo "
                + "agregar programador.");
        }
        /* Se asigna el programador al array de programadores */
        programadores[tamanoEquipo] = programador;
        tamanoEquipo++;
    }

    /**
     * Método que determina si un campo evaluado no contiene
     * algún dígito y si su longitud no debe ser superior a 20
     * caracteres, en caso contrario, genera las excepciones
     * correspondientes
     * @param campo Parámetro que define el array de caracteres
     * que conforma el campo evaluado para indicar que debe
     * no poder tener dígitos o que la longitud no debe ser superior a 20
     * caracteres
     * @throws Exception Lanzada cuando el campo no cumple los
     * requisitos
     */
    static void validarCampo(String campo) throws Exception {
        for (int j = 0; j < campo.length(); j++) {
            char c = campo.charAt(j);
            if (Character.isDigit(c)) {
                throw new Exception("El nombre no puede tener dígitos.");
            }
        }
        if (campo.length() > 20) {
            throw new Exception("La longitud no debe ser superior a 20 "
                + "caracteres.");
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nombre del equipo = ");
        String nombreEquipo = scanner.nextLine();
        System.out.print("Universidad = ");
        String universidad = scanner.nextLine();
        System.out.print("Lenguaje de programación = ");
        String lenguaje = scanner.nextLine();
        EquipoMaratonProgramacion equipo = new
            EquipoMaratonProgramacion(nombreEquipo, universidad,
            lenguaje);
        System.out.println("Datos de los integrantes del equipo");
        for (int i = 0; i < 3; i++) {
            System.out.print("Nombre del integrante = ");
            String nombreProgramador = scanner.nextLine();
            validarCampo(nombreProgramador); /* Valida que el
                nombre cumpla con los requisitos */
            System.out.print("Apellidos del integrante = ");
            String apellidosProgramador = scanner.nextLine();
            validarCampo(apellidosProgramador); /* Valida que el
                apellido sea correcto */
            Programador programador = new
                Programador(nombreProgramador,
                apellidosProgramador); // Crea un programador
            equipo.anadir(programador); /* Añade el programador al
                array de programadores */
        }
    }
}
