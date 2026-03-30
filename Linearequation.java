/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latihanenkapsulasi;

/**
 *
 * @author ikman
 */
public class LinearEquation {

    // Atribut private (Konsep Enkapsulasi)
    private double a;
    private double b;
    private double c;
    private double d;
    private double e;
    private double f;

  
    LinearEquation() {
        a = 0;
        b = 0;
        c = 0;
        d = 0;
        e = 0;
        f = 0;
    }

    // Konstruktor berparameter
    LinearEquation(double a, double b, double c, double d, double e, double f) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.e = e;
        this.f = f;
    }

    // Enam method get untuk mengakses atribut private
    public double getA() { return a; }
    public double getB() { return b; }
    public double getC() { return c; }
    public double getD() { return d; }
    public double getE() { return e; }
    public double getF() { return f; }

    // Method isSolvable: mengembalikan true jika ad - bc tidak sama dengan 0
    public boolean isSolvable() {
        return (a * d - b * c) != 0;
    }

    // Method getX: x = (ed - bf) / (ad - bc)
    public double getX() {
        return (e * d - b * f) / (a * d - b * c);
    }

    // Method getY: y = (af - ec) / (ad - bc)
    public double getY() {
        return (a * f - e * c) / (a * d - b * c);
    }

}