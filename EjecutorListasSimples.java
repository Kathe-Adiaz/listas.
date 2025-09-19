package com.mycompany.ejecutorlistassimples;

import java.util.Scanner;

public class EjecutorListasSimples {

    public static void main(String[] args) {
        ListasSimples lista = new ListasSimples();
        Scanner entrada = new Scanner(System.in);
        int opcion, valor;
        do{
           System.out.println("\n\n\tMenu de opciones");
           System.out.println("1. Enlazar nodo al principio");
           System.out.println("2. Enlazar nodo al final");
           System.out.println("3. Enlazar nodo en la mitad");
           System.out.println("4. Eliminar nodo al inicio");
           System.out.println("5. Eliminar nodo al final");
           System.out.println("6. Eliminar nodo en la mitad");
           System.out.println("7. Eliminar nodo por dato");
           System.out.println("8. Mostrar Lista");
           System.out.println("9. Salir");
           System.out.print("Opcion: ");
           opcion = entrada.nextInt();
           switch (opcion){
               case 1:
                   System.out.print("Ingrese el valor a enlazar al principio: ");
                   valor = entrada.nextInt();
                   lista.InsertarNodoCabeza(valor);
                   break;
               case 2:
                   System.out.print("Ingrese el valor a enlazar al final: ");
                   valor = entrada.nextInt();
                   lista.InsertarNodoFinal(valor);
                   break;
               case 3:
                   System.out.print("Ingrese el valor a enlazar en la mitad: ");
                   valor = entrada.nextInt();
                   lista.InsertarNodoMitad(valor);
                   break;
               case 4:
                   lista.EliminarInicio();
                   break;
               case 5:
                   lista.EliminarFinal();
                   break;
               case 6:
                   lista.EliminarMitad();
                   break;
               case 7:
                   System.out.print("Ingrese el dato a eliminar: ");
                   valor = entrada.nextInt();
                   lista.EliminarPorDato(valor);
                   break;
               case 8:
                   lista.MostrarLista();
                   break;
               case 9:
                   System.out.println("Fin del Programa");
                   break;
               default:
                   System.out.println("Opción invalida");
           }
        } while(opcion != 9);
        entrada.close();
    }
}