package com.mycompany.ejecutorlistassimples;

public class ListasSimples {
    Nodo cabeza;

    private int tamaño() {
        int contador = 0;
        Nodo actual = cabeza;
        while (actual != null) {
            contador++;
            actual = actual.siguiente;
        }
        return contador;
    }

    public void InsertarNodoCabeza(int dato){
        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
    }
    
    public void InsertarNodoFinal(int dato){
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
    }

    public void InsertarNodoMitad(int dato){
        int tam = tamaño();
        int posicionMitad = tam / 2; 

        if (cabeza == null || posicionMitad == 0) {
            InsertarNodoCabeza(dato);
            return;
        }

        Nodo nuevo = new Nodo(dato);
        Nodo actual = cabeza;
        int contador = 1;
        while (contador < posicionMitad) {
            actual = actual.siguiente;
            contador++;
        }
        nuevo.siguiente = actual.siguiente;
        actual.siguiente = nuevo;
    }

    public void EliminarInicio(){
        if (cabeza == null) {
            System.out.println("Lista vacia, no se puede eliminar al inicio.");
            return;
        }
        cabeza = cabeza.siguiente;
    }

    public void EliminarFinal(){
        if (cabeza == null) {
            System.out.println("Lista vacía, no se puede eliminar al final.");
            return;
        }
        if (cabeza.siguiente == null) {
            cabeza = null;
            return;
        }
        Nodo actual = cabeza;
        while (actual.siguiente.siguiente != null) {
            actual = actual.siguiente;
        }
        actual.siguiente = null;
    }

    public void EliminarMitad(){
        int tam = tamaño();
        if (tam == 0) {
            System.out.println("Lista vacia, no se puede eliminar.");
            return;
        }
        if (tam == 1) {
            cabeza = null;
            return;
        }

        int posicionMitad = tam / 2; 

        if (posicionMitad == 0) {
            EliminarInicio();
            return;
        }

        Nodo actual = cabeza;
        int contador = 1;
        while (contador < posicionMitad) {
            actual = actual.siguiente;
            contador++;
        }
        if (actual.siguiente != null) {
            actual.siguiente = actual.siguiente.siguiente;
        }
    }

    public void EliminarPorDato(int dato){
        if (cabeza == null) {
            System.out.println("Lista vacia, no se puede eliminar.");
            return;
        }
        if (cabeza.contenido == dato) {
            cabeza = cabeza.siguiente;
            return;
        }
        Nodo actual = cabeza;
        while (actual.siguiente != null && actual.siguiente.contenido != dato) {
            actual = actual.siguiente;
        }
        if (actual.siguiente == null) {
            System.out.println("Dato no encontrado en la lista.");
            return;
        }
        actual.siguiente = actual.siguiente.siguiente;
    }

    public void MostrarLista(){
        Nodo q = cabeza;
        if (q == null) {
            System.out.println("Lista vacía.");
            return;
        }
        while(q != null){
            System.out.print(q.contenido + " -> ");
            q = q.siguiente;
        }
        System.out.println("null");
    }
}