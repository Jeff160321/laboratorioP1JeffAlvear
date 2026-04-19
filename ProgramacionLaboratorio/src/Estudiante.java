public class Estudiante {

    private Integer ci;
    private String nombre;
    private String carrera;
    private Integer nivel;
    public Estudiante(Integer ci, String nombre, String carrera, Integer nivel) {
        this.ci = ci;
        this.nombre = nombre;
        this.carrera = carrera;
        this.nivel = nivel;
    }
    public Integer getCi() {
        return ci;
    }
    public String getNombre() {
        return nombre;
    }
    public String getCarrera() {
        return carrera;
    }
    public Integer getNivel() {
        return nivel;
    }
    public String toString() {
        return "CI: " + ci + "-----Nombre: " + nombre +
               "-----Carrera: " + carrera + "-----Nivel: " + nivel;
    }
    public boolean equals(Object obj) {
        if (obj instanceof Estudiante) {
            Estudiante e = (Estudiante) obj;
            return this.ci.equals(e.ci); 
        }
        return false;
    }
    public int hashCode() {
        return ci.hashCode();
    }
}