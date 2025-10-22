
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Usuario
 */
public class CuentaAhorro extends CuentaBancaria {
    
    private double tasaInteres; 
    private int meses;
    private double montoAdicional;

    public CuentaAhorro() {
        
    }
    
    public CuentaAhorro(double tasaInteres, int meses, double montoAdicional) {
        this.tasaInteres = tasaInteres;
        this.meses = meses;
        this.montoAdicional = montoAdicional;
    }

    public CuentaAhorro(double tasaInteres, int meses, double montoAdicional, String numeroCuenta, String titular, double saldoActual) {
        super(numeroCuenta, titular, saldoActual);
        this.tasaInteres = tasaInteres;
        this.meses = meses;
        this.montoAdicional = montoAdicional;
    }

    public double getTasaInteres() {
        return tasaInteres;
    }

    public void setTasaInteres(double tasaInteres) {
        this.tasaInteres = tasaInteres;
    }

    public int getMeses() {
        return meses;
    }

    public void setMeses(int meses) {
        this.meses = meses;
    }

    public double getMontoAdicional() {
        return montoAdicional;
    }

    public void setMontoAdicional(double montoAdicional) {
        this.montoAdicional = montoAdicional;
    }
    
    public double depositoAcumulado(){
        return montoAdicional * meses;
    }
    
    public double baseInteres(){
        return (tasaInteres / 100) * meses;
    }
    
    public double calcularInteres(){
        double interes = ((getSaldoActual() + (montoAdicional * meses)) * (tasaInteres / 100) * meses);
        return interes;
        
    }
    
    public double saldoFinal(){
        double saldoFinal = getSaldoActual() + (montoAdicional * meses) + calcularInteres();
        if(saldoFinal > 1000){
            cupon();
        }
        return saldoFinal;
    }
    
    public void cupon(){
        JOptionPane.showMessageDialog(null, "Usted se ha hecho acreedor de un cupon de descuentos en TECNO PC", "Cupon", JOptionPane.INFORMATION_MESSAGE);
    }
    
    @Override
    public String mostrarInfo(){
        String info = super.mostrarInfo();
        return info + "\n" + "Tasa De Interes Ingresado: " + tasaInteres + "\n" + "Meses: " + meses + "\n" + "Monto Adicional: " + montoAdicional + "\nDeposito Mensual: " + montoAdicional + "\n" +  "Deposito Acumulador: " + depositoAcumulado() +" \nInteres Generado: " + calcularInteres() + "\n" + "Saldo Final: " + saldoFinal();
    }
    
}
