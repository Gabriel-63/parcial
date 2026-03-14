/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.parcial1_12026;

/**
 *
 * @author umg
 */

public class Maquinista extends Empleado {

    private String rango;

    public String getRango() {
        return rango;
    }

    public void setRango(String rango) {
        this.rango = rango;
    }

    @Override
    public double calcularSueldo() {

        double base = getSalarioBase().doubleValue();

        return base + 500;

    }

}
