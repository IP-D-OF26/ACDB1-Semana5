import java.util.Scanner;
public class Ejercicio01_PlanillaLuz {
    public static void main(String[] args) {
        double costoKw, cantidadKw, totalPlan, descuento;
        int edad;
        Scanner tcl = new Scanner(System.in);
        System.out.print("Deme el Costo Kw, Cantidad Kw, edad: ");
        costoKw = tcl.nextDouble();
        cantidadKw = tcl.nextDouble();
        edad = tcl.nextInt();
        totalPlan = costoKw * cantidadKw;
        //SINTAXIS O FORMATO DEL IF-TERNARIO
        //variableResultante = (condicion) ? [sentencia_SI] : [sentencia_NO] ; 
        descuento = (edad > 65) ? (totalPlan * 0.1) : 0 ;
        totalPlan -= descuento; // totalPlan = totalPlan - descuento;
        System.out.println("Tu panilla es de: $"+totalPlan+" con descuento de: $"+descuento);
    }
}
