/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.danielmelladoyujie.pr4entornos;

import java.util.ArrayList;

/**
 * La clase representa un cajero que gestiona los productos de un ticket,
 * realiza el cobro de los clientes y muestra el cierre de la caja del día.
 * 
 * De cada cajero, guarda el nombre del cajero, el número de tickets emitidos,
 * el total facturado, la lista de productos del ticket actual.
 * 
 * @author loren
 */
public class Cajero {
    String n;
    int c;
    double t;
    ArrayList<Producto> ps;

    /**
     * Constructor de la clase cajero
     * 
     * Inicializa el número de tickets a cero, el total facturado a cero
     * y crea una lista de productos vacía
     * 
     * @param n nombre del cajero
     */
    public Cajero(String n) {
        this.n = n;
        this.c = 0;
        this.t = 0;
        this.ps = new ArrayList<>();
    }

    /**
     * Añade un producto al ticket 
     * 
     * @param p producto que se va a añadir al ticket
     */
    public void ANADIRPRODUCTO(Producto p) {
        ps.add(p);
    }

    /**
     * Elimina un producto del ticket actual
     * 
     * En el caso de que el producto no esté en la lista, no se hace ningún cambio
     * 
     * @param p producto que se va a eliminar del ticket
     */
    public void eliminarProDUCTO(Producto p) {
        ps.remove(p);
    }

    /**
     * Calcula el subtotal de los productos, su IVA correspondiente y el total
     * final. Después imprime el ticket por pantalla, incrementa el numero total
     * de tickets emitidos, suma el total al importe total facturado y vacía 
     * la lista de los productos
     */
    public void cobrar() {
        double subt = 0;
        for (Producto p : ps) {
            subt = subt + p.calcularImporte();
        }
        double iva = subt * 0.21;
        double tot = subt + iva;

        System.out.println("===== TICKET =====");
        System.out.println("Cajero: " + n);
        for (Producto p : ps) {
            System.out.println(p.getNombre() + " x" + p.getCantidad()
                    + " = " + String.format("%.2f", p.calcularImporte()) + " EUR");
        }
        System.out.println("------------------");
        System.out.println("Subtotal: " + String.format("%.2f", subt) + " EUR");
        System.out.println("IVA (21%): " + String.format("%.2f", iva) + " EUR");
        System.out.println("TOTAL: " + String.format("%.2f", tot) + " EUR");
        System.out.println("==================");

        c = c + 1;
        t = t + tot;
        ps.clear();
    }

    /**
     * Muestra por pantalla el total del cierre del día
     * 
     * Calcula el IVA total recaudado a partir del total facturado.
     * Imprime el nombre del cajero, el número de tickets emitidos, el total
     * facturado y el IVA recaudado
     *
     */
    public void cierreCaja() {
        double ivaRec = t - (t / (1 + 0.21));

        System.out.println("===== CIERRE DE CAJA =====");
        System.out.println("Cajero: " + n);
        System.out.println("--------------------------");
        System.out.println("Tickets emitidos: " + c);
        System.out.println("Total facturado:  " + String.format("%.2f", t) + " EUR");
        System.out.println("IVA recaudado:    " + String.format("%.2f", ivaRec) + " EUR");
        System.out.println("==========================");
    }

    /**
     * Indica si el ticket está vacio (si contiene algun producto)
     * @return Devuelve true si el ticket no tiene productos
     *          Devuelve false si el ticket contiene algún producto
     */
    public boolean ticketVacio() {
        return ps.isEmpty();
    }

    /**
     * Devuelve el número de tickets emitidos en el día
     * 
     * @return número de tickets emitidos 
     */
    public int getTicketsEmitidos() {
        return c;
    }

    /**
     * Devuelve el total facturado durante el día
     * 
     * @return total facturado, incluyendo el IVA
     */
    public double getTotalDia() {
        return t;
    }
}
