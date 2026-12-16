package clases;

public class Trabajador extends Persona{

	public Trabajador(String dni, String nombre) {
		super(dni, nombre);
		// TODO Auto-generated constructor stub
	}

	private String usuario;
	private String contrasenia;
	private Cargo cargo;
	
	@Override
	public String toString() {
		return "Trabajador [usuario=" + usuario + ", contrasenia=" + contrasenia + ", cargo=" + cargo + "]";
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getContrasenia() {
		return contrasenia;
	}

	public void setContrasenia(String contrasenia) {
		this.contrasenia = contrasenia;
	}

	public Cargo getCargo() {
		return cargo;
	}

	public void setCargo(Cargo cargo) {
		this.cargo = cargo;
	}

	public Trabajador(String dni, String nombre, String usuario, String contrasenia, Cargo cargo) {
		super(dni, nombre);
		this.usuario = usuario;
		this.contrasenia = contrasenia;
		this.cargo = cargo;
	}

	
	@Override
	public void visualizar() {
		// TODO Auto-generated method stub
		System.out.println("DNI: " + getDni() + "  Nombre: " + getNombre() + " Contraseña: " + getContrasenia() + " Cargo: " + getCargo());	
	}
}
