import java.time.LocalDate;

public class Cuenta
{
    private String codCuenta;
    private double saldo;
    private String nombreCuentaHabiente;
    private String fechaCreacion;
    private int cantDepositosRealizados;
    private int cantRetirosExitososRealizados;
    private static int cantCuentasCreadas = 0;
    
    public Cuenta(double pSaldo){
        cantCuentasCreadas++;
        this.codCuenta= "cta-" + cantCuentasCreadas;
        
        if(pSaldo < 0){
            this.saldo = 0;
        } else {
            this.saldo = pSaldo;
        }
        
        this.nombreCuentaHabiente = ""; 
        this.fechaCreacion = LocalDate.now().toString();
        this.cantDepositosRealizados = 0;
        this.cantRetirosExitososRealizados = 0;
    }
    
    
    public Cuenta(String nombreCuentaHabiente, double pSaldo){
        this(pSaldo);
        this.nombreCuentaHabiente = nombreCuentaHabiente;
    }
    
    public void setNombreCuentaHabiente(String pNombreCuentaHabiente){
        this.nombreCuentaHabiente = pNombreCuentaHabiente;
        
    }
    
    public String getCodCuenta(){
        return codCuenta;
    }
    
    public double getSaldo(){
        return saldo;
    }
    
    public double depositar(double monto){
        if (monto>0){
            saldo += monto;
            cantDepositosRealizados++;
        }
        return saldo;

    }
    
    public double retirar(double monto){
        if(validarRetiro(monto)){
            saldo -= monto;
            cantRetirosExitososRealizados++;
            
        }
        return saldo;

    }
    
    private boolean validarRetiro(double monto){
        if(monto > 0 && monto <= saldo){
            return true;
        } else {
            return false;
        }
    }

    
    public static int getCantCuentasCreadas(){
        return cantCuentasCreadas;
    }
    
    public String toString(){
        String info = "";
    
        info += "Código cuenta: " + codCuenta + "\n";
        info += "Nombre: " + (nombreCuentaHabiente.equals("") ? "No asignado" : nombreCuentaHabiente) + "\n";
        info += "Saldo: " + saldo + "\n";
        info += "Fecha de creación: " + fechaCreacion + "\n";
        info += "Depósitos realizados: " + cantDepositosRealizados + "\n";
        info += "Retiros exitosos: " + cantRetirosExitososRealizados + "\n";
    
        return info;
    }


}
    
    

   

