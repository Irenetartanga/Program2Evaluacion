package clases;

public class Profesor {
	private String email;
	private String nombre;
	private int numeroDepartamento;
	
	public static boolean validarEmail(String email) {
        if (email == null) return false;

        // Expresión regular:
        // ^          -> inicio de la cadena
        // [a-zA-Z0-9._]+ -> nombre de usuario: letras, números, . y _
        // @          -> arroba
        // [a-zA-Z]+  -> dominio: solo letras
        // \.         -> punto separador
        // [a-zA-Z]+  -> extensión: solo letras
        // $          -> fin de cadena
        String regex = "^[a-zA-Z0-9._]+@[a-zA-Z]+\\.[a-zA-Z]+$";

        return email.matches(regex);
    }

}
