package org.Sistema.EstudianteyCurso;

public class Curso{

    private String nombreCurso;
    private int creditos;

    public String getnombreCurso(){
        return nombreCurso;
    }

    public void setnombreCurso(String nombreCurso){
        this.nombreCurso=nombreCurso;
    }

    public int getcreditos(){
        return creditos;
    }

    public void setcreditos(int creditos){
        this.creditos=creditos;
    }


}