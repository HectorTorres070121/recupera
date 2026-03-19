public class Desarrollador extends Empleado{
    //Atributos: lenguaje, horasTrabajo
    protected String lenguaje;
    protected int horasTrabajo;

//Métodos: programar(), mostrarHoras(), trabajarMas(
    public void programar(){
        System.out.println("estoy programando en "+lenguaje);
    }
    public void mostrarHoras(){
        System.out.println("horas de trabajo"+horasTrabajo);
    }
    public void trabajarMas(){
    horasTrabajo++;
    }
}
