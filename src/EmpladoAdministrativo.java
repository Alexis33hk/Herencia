public class EmpladoAdministrativo extends Empleado {
    protected double bonificacion;



    public EmpladoAdministrativo() {
    }

    public EmpladoAdministrativo(String nombre, int edad, double salarioBase, double bonificacion) {
        super(nombre, edad, salarioBase);
        this.bonificacion = bonificacion;
    }

    public double getBonificacion() {
        return bonificacion;
    }

    public void setBonificacion(double bonificacion) {
        this.bonificacion = bonificacion;
    }

    @Override
    public String toString() {
        return super.toString() +
                "bonificacion=" + bonificacion +
                '}';
    }

    public void mostrarinformacion() {

        System.out.println("Nombre" + nombre);
        System.out.println("Edad" + edad);
        System.out.println("Salario base" + salarioBase);
        System.out.println("Bonificacion"+ bonificacion);

    }
    public double calcularSalario(double cal){
        cal = salarioBase+bonificacion;
        return cal;
    }
}