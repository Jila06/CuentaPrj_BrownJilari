import java.util.ArrayList;
import java.util.Scanner;

public class PrincipalCuenta{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Cuenta> cuentas = new ArrayList<>();
        Cuenta cuentaActual = null;
        int opcion = 0;
        
        do{
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Crear cuenta");
            System.out.println("2. Cantidad de cuentas creadas");
            System.out.println("3. Listar cuentas");
            System.out.println("4. Seleccionar cuenta actual");
            System.out.println("5. Asignar nombre");
            System.out.println("6. Depositar");
            System.out.println("7. Retirar");
            System.out.println("8. Consultar saldo");
            System.out.println("9. Ver estado cuenta");
            System.out.println("10. Salir");
            System.out.print("Opción: ");
            
           
            opcion = sc.nextInt();
            sc.nextLine();
            
            switch (opcion){
                case 1:
                    System.out.print("¿Desea ingresar nombre? (si/no): ");
                    String resp = sc.nextLine().trim();
                    
                    if(resp.equalsIgnoreCase("si")){
        
                        System.out.print("Ingrese nombre: ");
                        String nombre = sc.nextLine();

                        System.out.print("Ingrese saldo inicial: ");
                        double saldo = sc.nextDouble();
                        sc.nextLine();

                        Cuenta nueva = new Cuenta(nombre, saldo);
                        cuentas.add(nueva);

                        System.out.println("Cuenta creada: " + nueva.getCodCuenta());

                    } else {
        
                        System.out.print("Ingrese saldo inicial: ");
                        double saldo = sc.nextDouble();
                        sc.nextLine();

                        Cuenta nueva = new Cuenta(saldo);
                        cuentas.add(nueva);

                        System.out.println("Cuenta creada: " + nueva.getCodCuenta());
                    }
                    break;
                    
                case 2:
                    System.out.println("Cantidad de cuentas: " + Cuenta.getCantCuentasCreadas());
                    break;
                    
                case 3:
                    for(Cuenta c : cuentas){
                        System.out.println(c);
                    }
                    break;
                    
                case 4:
                    System.out.print("Ingrese código de cuenta: ");
                    String cod = sc.nextLine();
                    
                    boolean encontrada = false;
                    
                    for(Cuenta c : cuentas){
                        if(c.getCodCuenta().equals(cod)){
                            cuentaActual = c;
                            encontrada = true;
                            System.out.println("Cuenta seleccionada.");
                            break;
                        }
                    }
                    
                    if(!encontrada){
                        System.out.println("Cuenta no encontrada.");
                    }
                    break;
                    
                case 5:
                    if(cuentaActual != null){
                        System.out.print("Ingrese nombre: ");
                        String nombre = sc.nextLine();
                        cuentaActual.setNombreCuentaHabiente(nombre);
                    } else {
                        System.out.println("Seleccione una cuenta primero.");
                    }
                    break;
                
                case 6:
                    if(cuentaActual != null){
                        System.out.print("Monto a depositar: ");
                        double monto = sc.nextDouble();
                        sc.nextLine();
                        cuentaActual.depositar(monto);
                        System.out.println("Deposito realizado. Nuevo saldo: " + cuentaActual.getSaldo());
                    } else {
                        System.out.println("Seleccione una cuenta primero.");
                    }
                    break;
                    
                case 7:
                    if(cuentaActual != null){
                        System.out.print("Monto a retirar: ");
                        double monto = sc.nextDouble();
                        sc.nextLine();
                        cuentaActual.retirar(monto);
                        System.out.println("Retiro realizado. Nuevo saldo: " + cuentaActual.getSaldo());
                    } else {
                        System.out.println("Seleccione una cuenta primero.");
                    }
                    break;
                case 8:
                    if(cuentaActual != null){
                        System.out.println("Saldo: " + cuentaActual.getSaldo());
                    } else {
                        System.out.println("Seleccione una cuenta primero.");
                    }
                    break;
                
                case 9:
                    if(cuentaActual != null){
                        System.out.println(cuentaActual);
                    } else {
                        System.out.println("Seleccione una cuenta primero.");
                    }
                    break;
                
                case 10:
                    System.out.println("Saliendo...");
                    break;
                
                default:
                    System.out.println("Opción inválida.");
                }      
        }while(opcion!= 10);
        
        sc.close();
    }
    
}

