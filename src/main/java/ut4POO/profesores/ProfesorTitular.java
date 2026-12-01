package ut4POO.profesores;

public class ProfesorTitular extends Profesor {

    private int aniosAntiguedad;

    public ProfesorTitular(String dniProfesor, String nombre, String apellidos, int edad, Asignaturas modulo, int aniosAntiguedad) {
        super(dniProfesor, nombre, apellidos, edad, modulo);
        this.aniosAntiguedad = aniosAntiguedad;
    }

    @Override
    public void importeNomina(float sueldoBase, float complementos) {
        setNomina(sueldoBase + complementos - (aniosAntiguedad * 10));
    }

    @Override
    public String toString() {
        return "ProfesorTitular [aniosAntiguedad=" + aniosAntiguedad + ", toString()=" + super.toString() + "]";
    }
}