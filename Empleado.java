public class Empleado {
    //Atributos private: nombre, edad, salario, puesto
    private String nombre;
    private int edad;
    private double salario;
    private String puesto;
    static int totalEmpleados=0;
    //setters and getters
    public void setNombre(String nombre){
       this.nombre=nombre;
    }
    public String getNombre(){
        return nombre;
    }
    
    public void setEdad(int edad){
       this.edad=edad;
    }
    public int getEdad(){
        return edad;
    }
    
    public void setSalario(double salario){
       this.salario=salario;
    }
    public double getSalario(){
        return salario;
    }
    
    public void setPuestp(String puesto){
       this.puesto=puesto;
    }
    public String getPuesto(){
        return puesto;
    }
    //constructores vacios y con parametros
    public Empleado(){
        totalEmpleados++;
    }

    public Empleado (String nombre, int edad, double salario, String puesto){
        this.nombre=nombre;
    }

}
