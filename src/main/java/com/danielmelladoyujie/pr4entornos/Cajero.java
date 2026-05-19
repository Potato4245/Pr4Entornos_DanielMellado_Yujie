/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.danielmelladoyujie.pr4entornos;

import java.util.ArrayList;

/**
 *
 * @author loren
 */
public class Cajero {

    private String nombreCajero;
    private int contadorTickets;
    private double totalFacturado;
    private ArrayList<Producto> listaProductos;

    public Cajero(String n) {
        this.nombreCajero = n;
        this.contadorTickets = 0;
        this.totalFacturado = 0;
        this.listaProductos = new ArrayList<>();
    }

    public void añadirProducto(Producto producto) {
        getListaProductos().add(producto);
    }

    public void eliminarProducto(Producto producto) {
        getListaProductos().remove(producto);
    }

    public void cobrar() {
        double subtotal = 0;
        subtotal = calcularSubtotal(subtotal);
        double iva = subtotal * PORCENTAJE_IVA;
        double total = subtotal + iva;

        imprimirTicket(subtotal, iva, total);

        actualizarDatosCaja(total);
    }

    private void actualizarDatosCaja(double total) {
        setContadorTickets(getContadorTickets() + 1);
        setTotalFacturado(getTotalFacturado() + total);
        getListaProductos().clear();
    }

    private void imprimirTicket(double subtotal, double iva, double total) {
        System.out.println("===== TICKET =====");
        System.out.println("Cajero: " + getNombreCajero());
        for (Producto p : getListaProductos()) {
            System.out.println(p.getNombre() + " x" + p.getCantidad()
                    + " = " + String.format("%.2f", p.calcularImporte()) + " EUR");
        }
        System.out.println("------------------");
        System.out.println("Subtotal: " + String.format("%.2f", subtotal) + " EUR");
        System.out.println("IVA (21%): " + String.format("%.2f", iva) + " EUR");
        System.out.println("TOTAL: " + String.format("%.2f", total) + " EUR");
        System.out.println("==================");
    }

    private double calcularSubtotal(double subtotal) {
        for (Producto p : getListaProductos()) {
            subtotal = subtotal + p.calcularImporte();
        }
        return subtotal;
    }
    private static final double PORCENTAJE_IVA = 0.21;

    public void cierreCaja() {
        double ivaRecaudado = getTotalFacturado() - (getTotalFacturado() / (1 + PORCENTAJE_IVA));

        System.out.println("===== CIERRE DE CAJA =====");
        System.out.println("Cajero: " + getNombreCajero());
        System.out.println("--------------------------");
        System.out.println("Tickets emitidos: " + getContadorTickets());
        System.out.println("Total facturado:  " + String.format("%.2f", getTotalFacturado()) + " EUR");
        System.out.println("IVA recaudado:    " + String.format("%.2f", ivaRecaudado) + " EUR");
        System.out.println("==========================");
    }

    public boolean ticketVacio() {
        return getListaProductos().isEmpty();
    }

    public int getTicketsEmitidos() {
        return getContadorTickets();
    }

    public double getTotalDia() {
        return getTotalFacturado();
    }

    /**
     * @return the nombreCajero
     */
    public String getNombreCajero() {
        return nombreCajero;
    }

    /**
     * @param nombreCajero the nombreCajero to set
     */
    public void setNombreCajero(String nombreCajero) {
        this.nombreCajero = nombreCajero;
    }

    /**
     * @return the contadorTickets
     */
    public int getContadorTickets() {
        return contadorTickets;
    }

    /**
     * @param contadorTickets the contadorTickets to set
     */
    public void setContadorTickets(int contadorTickets) {
        this.contadorTickets = contadorTickets;
    }

    /**
     * @return the totalFacturado
     */
    public double getTotalFacturado() {
        return totalFacturado;
    }

    /**
     * @param totalFacturado the totalFacturado to set
     */
    public void setTotalFacturado(double totalFacturado) {
        this.totalFacturado = totalFacturado;
    }

    /**
     * @return the listaProductos
     */
    public ArrayList<Producto> getListaProductos() {
        return listaProductos;
    }

    /**
     * @param listaProductos the listaProductos to set
     */
    public void setListaProductos(ArrayList<Producto> listaProductos) {
        this.listaProductos = listaProductos;
    }
}
