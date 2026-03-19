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
            System.out.println("2. Mostrar la lista de empleados");
            System.out.println("3. Buscar empleado por nombre");
            System.out.println("4. Modificar empleado");
            System.out.println("5.Calcular salario de un empleado");
            System.out.print("Seleccione una opción: ");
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
                    if (lstEmpleados.isEmpty()) {
                        System.out.println("No hay empleados registrados.");
                    } else {
                        for (Empleado e : lstEmpleados) {
                            System.out.println(e);
                        }
                    }
                    break;

                case 3:
                    for (Empleado p : lstEmpleados) {
                        System.out.println(p);
                    }
                case 4:
                    System.out.print("Ingrese el nombre del empleado a modificar: ");
                    String nombreModificar = teclado.next();
                    for (Empleado e : lstEmpleados) {
                        if (e.getNombre().equalsIgnoreCase(nombreModificar)) {
                            System.out.println("Empleado encontrado: " + e);
                            System.out.print("Ingrese nuevo salario base: ");
                            double nuevoSalario = teclado.nextDouble();
                            e.setSalarioBase(nuevoSalario);
                            System.out.println("Salario actualizado.");
                            break;
                        }
                    }
                    break;
            }
        } while (op != 5);

        teclado.close();
    }
}