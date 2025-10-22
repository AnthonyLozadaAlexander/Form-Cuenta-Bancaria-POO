/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Usuario
 */
public class CuentaCorriente extends CuentaBancaria{
    
    private double limiteCredito;
    private double montoUsado;
    private double cargoMantenimiento;
    
    public CuentaCorriente(){
        
    }

    public CuentaCorriente(double limiteCredito, double montoUsado, double cargoMantenimiento) {
        this.limiteCredito = limiteCredito;
        this.montoUsado = montoUsado;
        this.cargoMantenimiento = cargoMantenimiento;
    }

    public CuentaCorriente(double limiteCredito, double montoUsado, double cargoMantenimiento, String numeroCuenta, String titular, double saldoActual) {
        super(numeroCuenta, titular, saldoActual);
        this.limiteCredito = limiteCredito;
        this.montoUsado = montoUsado;
        this.cargoMantenimiento = cargoMantenimiento;
        
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }

    public void setLimiteCredito(double limiteCredito) {
        this.limiteCredito = limiteCredito;
    }

    public double getMontoUsado() {
        return montoUsado;
    }

    public void setMontoUsado(double montoUsado) {
        this.montoUsado = montoUsado;
    }

    public double getCargoMantenimiento() {
        return cargoMantenimiento;
    }

    public void setCargoMantenimiento(double cargoMantenimiento) {
        this.cargoMantenimiento = cargoMantenimiento;
    }
    
    public double interes(){
        return montoUsado * 0.02;
    }
    
    public double calcularDeuda(){
        double deuda = montoUsado + (montoUsado * 0.02);
        return deuda;
    }
    
    public double saldoFinal(){
        double saldoFinal = getSaldoActual() - cargoMantenimiento - calcularDeuda();
        return saldoFinal;
    }
    
    @Override
    public String mostrarInfo(){
        String info = super.mostrarInfo();
        return info + "\n" + "Limite Credito Ingresado: " + limiteCredito + "\n" + "Credito Utilizado: " + montoUsado + "\n" + "Cargo Mantenimiento: " + cargoMantenimiento + "\n" + "Interes: " + interes() +"$" + "\nDeuda: " + calcularDeuda() + "\n" + "Saldo Final: " + saldoFinal();
    }
    
}
