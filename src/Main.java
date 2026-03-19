import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        List<Empleado> lstEmpleados = new ArrayList<>();


        EmpladoAdministrativo ea1 = new EmpladoAdministrativo("Pedro", 35, 3200000, 120000);
        EmpleadoVentas eb1 = new EmpleadoVentas("Paula", 26, 2400000, 36000, 6);
        EmpleadoHoras ed1 = new EmpleadoHoras("Joaquin", 45, 130000, 14, 85000);

        lstEmpleados.add(ea1);
        lstEmpleados.add(eb1);
        lstEmpleados.add(ed1);

        int op;
        do {
            System.out.println("1. Crear un nuevo empleado");
            System.out.println("2. Mostrar a todos los  empleados");
            System.out.println("3 Mostrar solo empleados administrativos");
            System.out.println("4 Mostrar solo empleados por horas");
            System.out.println("5 Mostrar solo empleados por horas");
            System.out.println("6. Modificar empleado");
            System.out.println("7. Buscar empleado por nombre");
            System.out.println("6. Modificar empleado");
            System.out.print("8.Seleccione una opción: ");
            op = teclado.nextInt();

            switch (op) {
                case 1:
                    System.out.println("Ingrese el tipo de empleado:");
                    System.out.println("1. Administrativo");
                    System.out.println("2. Por Horas");
                    System.out.println("3. Ventas");
                    int tipo = teclado.nextInt();

                    System.out.print("Nombre: ");
                    String nombre = teclado.next();
                    System.out.print("Edad: ");
                    int edad = teclado.nextInt();
                    System.out.print("Salario base: ");
                    double salarioBase = teclado.nextDouble();

                    switch (tipo) {
                        case 1:
                            System.out.print("Bonificación: ");
                            double bonificacion = teclado.nextDouble();
                            lstEmpleados.add(new EmpladoAdministrativo(nombre, edad, salarioBase, bonificacion));
                            break;
                        case 2:
                            System.out.print("Horas trabajadas: ");
                            int horas = teclado.nextInt();
                            System.out.print("Valor por hora: ");
                            double valorHora = teclado.nextDouble();
                            lstEmpleados.add(new EmpleadoHoras(nombre, edad, salarioBase, horas, valorHora));
                            break;
                        case 3:
                            System.out.print("Total ventas: ");
                            double ventas = teclado.nextDouble();
                            System.out.print("Comisión: ");
                            double comision = teclado.nextDouble();
                            lstEmpleados.add(new EmpleadoVentas(nombre, edad, salarioBase, ventas, comision));
                            break;

                    }
                    break;



                case 2:
                    for (Empleado p : lstEmpleados) {
                        System.out.println(p);

                    }
                    break;
                case 3:
                    for (Empleado E: lstEmpleados){
                        if (E instanceof  EmpladoAdministrativo){
                            System.out.println(E);
                        }
                    }
                    break;
                case 4:
                    for (Empleado E: lstEmpleados){
                        if (E instanceof  EmpleadoHoras){
                            System.out.println(E);
                        }
                    }
                    break;
                case 5:
                    for (Empleado E: lstEmpleados){
                        if (E instanceof  EmpleadoVentas){
                            System.out.println(E);
                        }
                    }
                    break;
                case 6:
                    teclado.nextLine();
                    System.out.print("Ingrese el nombre del empleado a modificar (aumentar salario): ");
                    String nombreModificar = teclado.next();
                    for (Empleado e : lstEmpleados) {
                        if (e.getNombre().equalsIgnoreCase(nombreModificar)) {
                            System.out.println("Empleado encontrado: " + e);
                            System.out.print("aumentar salario base: ");
                            double nuevoSalario = teclado.nextDouble();
                            e.setSalarioBase( e.getSalarioBase() + nuevoSalario );
                            System.out.println("Salario actualizado.");
                            break;
                        }
                    }
                    break;
                case 7:
                    teclado.nextLine();
                    System.out.print("Ingrese el nombre del empleado a modificar (aumentar salario): ");
                    String nombreModifica4 = teclado.next();
                    for (Empleado e : lstEmpleados) {
                        if (e.getNombre().equalsIgnoreCase(nombreModifica4)) {
                            System.out.println("Empleado encontrado: " + e);
                            System.out.print("aumentar salario base: ");
                            double nuevoSalario = teclado.nextDouble();
                            System.out.print("calcular salario nuevo  por bonificacion: ");
                            double bonificacion = teclado.nextDouble();
                            e.setSalarioBase( e.getSalarioBase() +( nuevoSalario * bonificacion) );
                            System.out.println("Salario actualizado.");
                            break;
                        }
                    }
                    break;
                case 8:
                    String nombre1;
                    System.out.println("INGRESE EL NOMBRE DEL EMPLEADO QUE DESEA BUSCAR");
                    nombre1 = teclado.next();
                    if(lstEmpleados.isEmpty()){
                        System.out.println("LA LISTA NO TIENE ELEMENTOS");
                    }else {
                        Empleado pj1 = null;
                        for (Empleado p : lstEmpleados) {
                            if (p.getNombre().equalsIgnoreCase(nombre1)) {
                                pj1 = p;
                                break;
                            }
                            break;
                        }
                        if (pj1 != null){
                            System.out.println("Empleado encontrado:"+ pj1);
                        }else{
                            System.out.println("No se encontro el empleado");
                        }
                        break;
                    }



            }
        } while (op != 9);

        teclado.close();
    }
}