
public class Cliente {
    private String nombre;
    private String apellidos;
    private String cedula;
    private char sexo;
    private String ubicacion;

    //metodo

    @Override
    public String toString() {
        return "Cliente" +
                "\nNombre: " + nombre +
                "\nApellidos: " + apellidos +
                "\nCedula: " + cedula +
                "\nSexo: " + sexo +
                "\nUbicacion: " + ubicacion;
    }

    public void suscribirse(Suscripcion s){
        System.out.println(nombre + " " + apellidos + " adquirió una suscripción " + s.getTipo());
    }
    //constructor 1
    public Cliente(String nombre, String apellidos, String cedula,
                   char sexo, String ubicacion) {

        this.nombre = nombre;
        this.apellidos = apellidos;
        this.cedula = cedula;
        this.sexo = sexo;
        this.ubicacion = ubicacion;
    }

    //Constructor 2
    public Cliente(String nombre, String apellido,
                   String cedula, String ubicacion) {
        this.nombre = nombre;
        this.apellidos = apellido;
        this.cedula = cedula;
        this.ubicacion = ubicacion;
    }

    //constructor por defecto
    public Cliente() {
    }

    //getter
    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getCedula() {
        return cedula;
    }

    public char getSexo() {
        return sexo;
    }

    public String getUbicacion() {
        return ubicacion;
    }
    //setter
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    //equals
    public boolean equals(Cliente cliente){
        return cedula.equals(cliente.cedula);
    }
}
