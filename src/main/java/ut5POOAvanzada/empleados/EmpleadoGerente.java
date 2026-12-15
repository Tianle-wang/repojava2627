package ut5POOAvanzada.empleados;

public class EmpleadoGerente extends EmpleadoAbstract {
    private double bonoPorObjetivos;

    public EmpleadoGerente(String nombre, String apellido, double salarioBase, double bonoPorObjetivos) {
        super(nombre, apellido, salarioBase);
        this.bonoPorObjetivos = bonoPorObjetivos;
    }

    public double getBonoPorObjetivos() {
        return bonoPorObjetivos;
    }

    public void setBonoPorObjetivos(double bonoPorObjetivos) {
        this.bonoPorObjetivos = bonoPorObjetivos;
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + this.bonoPorObjetivos;
    }
}