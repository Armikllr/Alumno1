/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica1;

/**
 *
 * @author Armando O
 */
public class Alumno1 {
    // Atributos
    private String nombre;
    private int edad;
    private String matricula;

    // Constructor por defecto
    public Alumno1() {
        this.nombre = "Desconocido";
        this.edad = 0;
        this.matricula = "Sin matrícula";
    }

    // Constructor con parámetros
    public Alumno1(String nombre, int edad, String matricula) {
        this.nombre = nombre;
        this.edad = edad;
        this.matricula = matricula;
    }

    // Métodos getters
    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getMatricula() {
        return matricula;
    }

    // Método para imprimir la información
    public void imprimirDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Matrícula: " + matricula);
    }

    // Método main para crear los objetos
    public static void main(String[] args) {
        // Objeto 1 con constructor por defecto
        Alumno1 alumnoA = new Alumno1();

        // Objeto 2 con constructor con parámetros
        Alumno1 alumnoB = new Alumno1("Laura", 20, "A123456");

        // Imprimir datos de ambos alumnos
        System.out.println("Datos del alumno A:");
        alumnoA.imprimirDatos();

        System.out.println("\nDatos del alumno B:");
        alumnoB.imprimirDatos();
    }
}
echo "# Alumno1" >> README.md 
git init 
git add README.md 
git commit -m "primer commit" 
git branch -M main 
git remote add origin https://github.com/Armikllr/Practica1.git
 git push -u origin main