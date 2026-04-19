import java.util.ArrayList;
public class Generica<T> {
    private ArrayList<T> lista;
    public Generica() {
        lista = new ArrayList<>();
    }
    public void agregar(T dato) {
        lista.add(dato);
    }
    public boolean eliminar(T dato) {
        return lista.remove(dato);
    }
    public ArrayList<T> obtenerLista() {
        return lista;
    }
    public boolean existe(T dato) {
        return lista.contains(dato);
    }
    public int tamaño() {
        return lista.size();
    }
}