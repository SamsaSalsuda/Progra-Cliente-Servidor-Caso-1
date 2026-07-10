package dominio;

public class Equipo {

    private String codigo;
    private String nombre;
    private String marca;
    private String numeroSerie;
    private String estado;

    public Equipo() {
    }

    public Equipo(String codigo, String nombre, String marca, String numeroSerie, String estado) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.marca = marca;
        this.numeroSerie = numeroSerie;
        this.estado = estado;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
