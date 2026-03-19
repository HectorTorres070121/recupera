public class Diseniador extends Empleado{
    //Atributos: herramienta, creatividad
    protected String herramienta;
    protected int creatividad;
//Métodos: diseniar(), mejorarCreatividad(), mostrarCreatividad( 
    public void diseniar(){
        System.out.println("el diseniador"+getNombre()+" esta diseniando");
    }

    public void mejorarCreatividad(){
        creatividad++;
    }
    public void mostrarCreatividad(){
        System.out.println(creatividad);
    }
}
