package org.Sistema.EstudianteyCurso;

public class EstudianteyCurso{

    private String nombre;
    private Curso curso;

    public EstudianteyCurso(){
        this.nombre="";
        this.curso= null;
    }

    public EstudianteyCurso(String nombre, Curso curso){
        this.nombre=nombre;
        this.curso=curso;
    }

    public void getInfoEstudiante(String nombre, Curso curso){
        if (curso == null) {
            System.out.println("Curso no asignado");
        }
        else{
            System.out.println("Nombre: " + nombre + "Curso: " + curso);
        }
    }

    @Override

    public String toString(){
        return "Nombre: " + nombre + "\n" + "Curso: " + curso + "\n";
    }

    public String getnombre(){
        return nombre;
    }

    public void setnombre(String nombre){
        this.nombre=nombre;
    }

    public Curso getcurso(){
        return curso;
    }

    public void setcurso(Curso curso){
        this.curso=curso;
    }

}