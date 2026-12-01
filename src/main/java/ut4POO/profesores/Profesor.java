package ut4POO.profesores;

public abstract class Profesor {
	
    private String dniProfesor;
    private String nombre;
    private String apellidos;
    private int edad;
    private float nomina;
    private Asignaturas modulo;
    
    public enum Asignaturas {
        BBDD,
        MARCAS,
        PROGRAMACION,
        ENTORNOS,
        INTERFACES
    }
    
    public Profesor(String dniProfesor, String nombre, String apellidos, int edad, Asignaturas modulo) {
        this.dniProfesor = dniProfesor;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
        this.modulo = modulo;
    }

    public abstract void importeNomina(float sueldoBase, float complementos);

    public float getNomina() {
        return nomina;
    }

    public void setNomina(float nomina) {
        this.nomina = nomina;
    }

    @Override
    public boolean equals(Object otro) {
        Profesor otroProfesor = (Profesor) otro;
        boolean iguales;
        if (this.nomina == otroProfesor.nomina) {
            iguales = true;
        } else {
            iguales = false;
        }
        return iguales;
    }

    @Override
    public String toString() {
        return "Profesor [dniProfesor=" + dniProfesor + ", nombre=" + nombre + ", apellidos=" + apellidos + ", edad=" + edad + ", nomina=" + nomina + ", modulo=" + modulo + "]";
    }
}