/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package holamundo;

/**
 *
 * @author sala311
 */
public class persona {
    private String nombre;
    int edad;
    
    public persona(String nombre, int edad){
        this.nombre=nombre;
        this.edad=edad;
    }

    public persona(String nombre) {
        {
            this.nombre=nombre;
        }
    }
    
    public void AsignarNombre(String nombre){
        this.nombre= nombre;
    }
    public void saludar()
    {
        System.out.println("Hola, mi nombre es:" + nombre); 
    }
          public void LaEdad()
    {
        System.out.println("Tengog: " + edad + "Años"); 
    }   
            }

