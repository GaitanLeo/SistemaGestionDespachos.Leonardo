
/**
 * Implementación genérica de una pila.
 * 
 * @param <T> tipo de dato
 */
public class Pila<T> {

    private T[] elementos;
    private int tope;
    private int capacidad;

    @SuppressWarnings("unchecked")
    public Pila(int capacidad) {
        this.capacidad = capacidad;
        this.elementos = (T[]) new Object[capacidad];
        this.tope = -1;
    }

    /**
     * Inserta un elemento en la pila
     * 
     * @param elemento elemento a insertar
     * @throws IllegalStateException si la pila está llena
     */
    public void push(T elemento) {
        if (estaLlena()) {
            throw new IllegalStateException("Pila llena");
        }
        elementos[++tope] = elemento;
    }

    /**
     * Retira el elemento del tope
     * 
     * @return elemento retirado
     * @throws IllegalStateException si la pila está vacía
     */
    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Pila vacía");
        }
        return elementos[tope--];
    }

    /**
     * Consulta el elemento del tope
     * 
     * @return elemento en el tope
     * @throws IllegalStateException si la pila está vacía
     */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Pila vacía");
        }
        return elementos[tope];
    }

    public boolean isEmpty() {
        return tope == -1;
    }

    public boolean estaLlena() {
        return tope == capacidad - 1;
    }

    public int size() {
        return tope + 1;
    }

    public int getCapacidad() {
        return capacidad;
    }
}