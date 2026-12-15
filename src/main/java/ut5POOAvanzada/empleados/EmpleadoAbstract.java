package ut5POOAvanzada.empleados;

import java.util.UUID;

public abstract class EmpleadoAbstract {
    private String nombre;
    private String apellido;
    private String idEmpleado;
    private double salarioBase;

    public EmpleadoAbstract(String nombre, String apellido, double salarioBase) {
        super();
        this.nombre = nombre;
        this.apellido = apellido;
        this.idEmpleado = UUID.randomUUID().toString(); // Se genera un id random que es casi imposible colisionar
        this.salarioBase = salarioBase;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public abstract double calcularSalario();

    @Override
    public String toString() {
        if (this instanceof EmpleadoGerente) {
            return "EmpleadoGerente [nombre=" + nombre + ", apellido=" + apellido + ", idEmpleado=" + idEmpleado + ", salarioBase=" + salarioBase + "]";
        } else if (this instanceof EmpleadoVendedor) {
            return "EmpleadoVendedor [nombre=" + nombre + ", apellido=" + apellido + ", idEmpleado=" + idEmpleado + ", salarioBase=" + salarioBase + "]";
        }else {
        	return "EmpleadoAbstract [nombre=" + nombre + ", apellido=" + apellido + ", idEmpleado=" + idEmpleado + ", salarioBase=" + salarioBase + "]";}
    }
}