package com.mycompany.empleado;
public class Empleado {
String nombre;
private double salario;
public Empleado(String nombre, double salario){
    this.nombre=nombre;
    this.salario=salario;
}
public String getNombre(){
    return nombre;
}
public void setSalario(double salario){
 if(salario<=0){
     System.out.println("Salario invalido");
     this.salario=0;
 }else
        System.out.println("Salario valido");
 this.salario=salario;

}
}
class Main{
    public static void main(String[] args) {
Empleado emp1=new Empleado("Pedro", 2000);

    }
}
