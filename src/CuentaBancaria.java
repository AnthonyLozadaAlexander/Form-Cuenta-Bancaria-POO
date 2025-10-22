/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Usuario
 */
public class CuentaBancaria {
    
   private String numeroCuenta;
   private String titular;
   private double saldoActual;
   
   public CuentaBancaria(){
       
   }

   public CuentaBancaria(String numeroCuenta, String titular, double saldoActual) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldoActual = saldoActual;
   }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldoActual() {
        return saldoActual;
    }

    public void setSaldoActual(double saldoActual) {
        this.saldoActual = saldoActual;
    }
   
   
   
   public String mostrarInfo(){
       return "Numero Cuenta: " + numeroCuenta + "\n" + "Titular: " + titular + "\n" + "Saldo: " + saldoActual + "\n";
       
   }
   
   
}
