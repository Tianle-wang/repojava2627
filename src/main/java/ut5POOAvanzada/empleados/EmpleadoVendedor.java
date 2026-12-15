package ut5POOAvanzada.empleados;

public class EmpleadoVendedor extends EmpleadoAbstract {
    private double comisionPorVenta;
    private double ventasRealizadas;

    public EmpleadoVendedor(String nombre, String apellido, double salarioBase, double comisionPorVenta) {
        super(nombre, apellido, salarioBase);
        this.comisionPorVenta = comisionPorVenta;
        this.ventasRealizadas = 0;
    }

    public void registrarVenta(double ventasRealizadas) {
        this.ventasRealizadas += ventasRealizadas;
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + (this.ventasRealizadas * this.comisionPorVenta);
    }

    public double getVentasRealizadas() {
        return ventasRealizadas;
    }

    public void setVentasRealizadas(double ventasRealizadas) {
        this.ventasRealizadas = ventasRealizadas;
    }

    public double getComisionPorVenta() {
        return comisionPorVenta;
    }

    public void setComisionPorVenta(double comisionPorVenta) {
        this.comisionPorVenta = comisionPorVenta;
    }
}