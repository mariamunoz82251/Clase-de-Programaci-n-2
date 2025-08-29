
package holamundo;

public class Holamundo {

   
    public static void main(String[] args) {
        persona personal= new persona("Camila",18);
  
        personal.saludar();
      personal.LaEdad();
                
        persona persona2 = new persona ("Nicolas");
        persona2.edad=26;

                persona2.saludar();
                persona2.LaEdad();
    }
    
}
