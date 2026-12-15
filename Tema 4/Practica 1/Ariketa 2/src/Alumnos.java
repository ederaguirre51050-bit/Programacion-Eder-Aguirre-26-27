 class Alumnos {
    protected int codigo;
    protected String nombre;
    protected String Domicilio;
    protected int telefono;

    public Alumnos(int codigo, String nombre, String domicilio, int telefono) {
        this.codigo = codigo;
        this.nombre = nombre;
        Domicilio = domicilio;
        this.telefono = telefono;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDomicilio() {
        return Domicilio;
    }

    public void setDomicilio(String domicilio) {
        Domicilio = domicilio;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

     @Override
     public String toString() {
         return "Alumnos{" +
                 "codigo=" + codigo +
                 ", nombre='" + nombre + '\'' +
                 ", Domicilio='" + Domicilio + '\'' +
                 ", telefono=" + telefono +
                 '}';
     }
 }
