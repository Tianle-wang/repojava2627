package ut3FundaPOO;

public class Empleado {
	private String NIF;
	private String Nombre;
	private int codEmpleado;
	private String Apellidos;
	private String direccion;
	private double salario;
	
	public Empleado(String nIF, String nombre, int codEmpleado, String apellidos, String direccion, double salario) {
		super();
		this.NIF = nIF;
		this.Nombre = nombre;
		this.codEmpleado = codEmpleado;
		this.Apellidos = apellidos;
		this.direccion = direccion;
		this.salario = salario;
	}
	
	
	public Empleado() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getNIF() {
		return NIF;
	}

	public void setNIF(String nIF) {
		NIF = nIF;
	}
	
	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
	}

	public int getCodEmpleado() {
		return codEmpleado;
	}

	public void setCodEmpleado(int codEmpleado) {
		this.codEmpleado = codEmpleado;
	}
	
	public String getApellidos() {
		return Apellidos;
	}

	public void setApellidos(String apellidos) {
		Apellidos = apellidos;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		this.salario = salario;
	}


	@Override
	public String toString() {
		return "Empleado [NIF=" + NIF + ", Nombre=" + Nombre + ", codEmpleado=" + codEmpleado + ", Apellidos="
				+ Apellidos + ", direccion=" + direccion + ", salario=" + salario + "]";
	}
	
	
	
	
	
	
}
