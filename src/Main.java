class Nodo {
    int valor;
    Nodo siguiente;

    public Nodo(int valor) {
        this.valor = valor;
        this.siguiente = null;
    }
}

class ListaEnlazada {
    private Nodo cabeza;

    public ListaEnlazada() {
        this.cabeza = null;
    }

    public void agregar(int valor) {
        Nodo nuevoNodo = new Nodo(valor);

        if (cabeza == null) {
            cabeza = nuevoNodo;
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevoNodo;
        }
    }

    public ListaEnlazada[] dividirParesImpares() {
        ListaEnlazada listaPares = new ListaEnlazada();
        ListaEnlazada listaImpares = new ListaEnlazada();

        Nodo actual = cabeza;

        while (actual != null) {
            if (actual.valor % 2 == 0) {
                // Es par
                listaPares.agregar(actual.valor);
            } else {
                // Es impar
                listaImpares.agregar(actual.valor);
            }
            actual = actual.siguiente;
        }

        return new ListaEnlazada[]{listaPares, listaImpares};
    }

    public void imprimir() {
        Nodo actual = cabeza;
        while (actual != null) {
            System.out.print(actual.valor);
            if (actual.siguiente != null) {
                System.out.print(" → ");
            }
            actual = actual.siguiente;
        }
        System.out.println(" → null");
    }

    public boolean estaVacia() {
        return cabeza == null;
    }
}

public class Main {
    public static void main(String[] args) {
        // Crear lista original: 1 → 2 → 3 → 4 → 5 → null
        ListaEnlazada listaOriginal = new ListaEnlazada();
        listaOriginal.agregar(1);
        listaOriginal.agregar(2);
        listaOriginal.agregar(3);
        listaOriginal.agregar(4);
        listaOriginal.agregar(5);

        System.out.println("Lista original:");
        listaOriginal.imprimir();

        ListaEnlazada[] resultados = listaOriginal.dividirParesImpares();
        ListaEnlazada listaPares = resultados[0];
        ListaEnlazada listaImpares = resultados[1];

        System.out.println("\nLista de pares:");
        listaPares.imprimir();

        System.out.println("Lista de impares:");
        listaImpares.imprimir();

        System.out.println("\n--- Prueba adicional ---");
        ListaEnlazada lista2 = new ListaEnlazada();
        lista2.agregar(10);
        lista2.agregar(15);
        lista2.agregar(20);
        lista2.agregar(25);
        lista2.agregar(30);

        System.out.println("Lista original 2:");
        lista2.imprimir();

        ListaEnlazada[] resultados2 = lista2.dividirParesImpares();
        System.out.println("Pares:");
        resultados2[0].imprimir();
        System.out.println("Impares:");
        resultados2[1].imprimir();
    }
}