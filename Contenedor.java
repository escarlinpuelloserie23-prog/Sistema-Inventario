public class Contenedor<T> {

    private T elemento;

    public void guardar(T elemento) {
        this.elemento = elemento;
    }

    public T recuperar() {
        return elemento;
    }
}
