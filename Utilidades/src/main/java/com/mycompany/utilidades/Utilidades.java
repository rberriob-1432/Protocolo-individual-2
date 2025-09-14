package com.mycompany.utilidades;
public class Utilidades {
double numero1, numero2;
public Utilidades(double numero1, double numero2){
    this.numero1=numero1;
    this.numero2=numero2;
}
public double Sumar(double numero1, double numero2){
        return numero1+numero2;
}
public double Restar(double numero1, double numero2){
        return numero1-numero2;
}
public double Multiplicacion(double numero1, double numero2){
        return numero1*numero2;
}
public double Division(double numero1, double numero2){
    return numero1/numero2;
   
}
}
class Main{
public static void main(String[] args) {
    double numero1=3;
    double numero2=5;
Utilidades u1= new Utilidades(3,5 );
    System.out.println("La suma es: "+u1.Sumar(numero1, numero2));
System.out.println("La resta es: "+u1.Restar(numero1, numero2));
System.out.println("La multiplicacion es: "+u1.Multiplicacion(numero1, numero2));
System.out.println("La division es: "+u1.Division(numero1, numero2));

    }
}
