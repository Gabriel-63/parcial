/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.parcial1_12026;

import java.math.BigDecimal;

/**
 *
 * @author umg
 */
public abstract class Empleado {
    private String nombre;
    private String dpi;
    private BigDecimal salarioBase;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDpi() {
        return dpi;
    }

    public void setDpi(String dpi) {
        this.dpi = dpi;
    }

    public BigDecimal getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(BigDecimal salarioBase) {

        if (salarioBase.doubleValue() < 0) {
            this.salarioBase = new BigDecimal("0");
        } else {
            this.salarioBase = salarioBase;
        }

    }

    public abstract double calcularSueldo();

}

