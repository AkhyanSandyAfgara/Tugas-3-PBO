/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bentuk;

/**
 *
 * @author AKHYAN
 */
public class Main {
    public static void main(String[] args) {
        Circle c = new Circle (7);
        Rectangle r = new Rectangle(5, 10);

        System.out.println("Luas Lingkaran: " + c.getArea());
        c.draw();

        System.out.println("Luas Persegi Panjang: " + r.getArea());
        r.draw();
    }
}