package org.Sistema.EstudianteyCurso;

import java.util.ArrayList;

public class Main{
    public static void main(String[]args){

        ArrayList<String> EstudiantesFmat = new ArrayList<>();
        EstudiantesFmat.add("Estudiante: Juan, Curso: Derecho");
        EstudiantesFmat.add("Estudiante: Ruben, Curso: No asignado");

        System.out.println(EstudiantesFmat);
            for (String nombre : EstudiantesFmat) {
                System.out.println(nombre);
            }
    }
}