package com.mycompany.cuentabancaria;
public class Cuentabancaria {
private int numeroCuenta;
private double saldo;
public String tipocuenta;
public Cuentabancaria(int numeroCuenta, double saldo, String tipocuenta){
    this.numeroCuenta=numeroCuenta;
    this.saldo=saldo;
    this.tipocuenta=tipocuenta;
}
public int getNumeroCuenta(){
    return numeroCuenta;
}
public double getSaldo(){
    return saldo;
}
public String getTipocuenta(){
    return tipocuenta;
}
public void Datos(){
    System.out.println("Numero de cuenta: "+numeroCuenta);
    System.out.println("Saldo: "+saldo);
    System.out.println("Tipo de cuenta: "+tipocuenta);
}
}
class Main{
    public static void main(String[] args) {
Cuentabancaria cb1=new Cuentabancaria(324412,29000,"Coriente");
cb1.Datos();
    }
}
