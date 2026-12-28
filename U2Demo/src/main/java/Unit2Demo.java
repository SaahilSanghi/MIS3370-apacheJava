
import javax.swing.JOptionPane;

/* --- How to create a Java program? ---
    1. Declare a public class with the identifier identical
       to the .java file name
    2. Put the pair of curly braces, within which you will
       enclose your class body.
    3. Declare your main() method within the class body.
    4. Put the inner pair of curly braces, within which you will
       enclose your main() body.
*/

public class Unit2Demo {
    public static void main(String[] args) {
        String userName; // declared a variable
        int myGPA;
        userName = JOptionPane.showInputDialog(null, "What's Your Name?");
        JOptionPane.showMessageDialog(null, "Hello, " + userName + "!");
        myGPA = Integer.parseInt(JOptionPane.showInputDialog(null,"What's your GPA?"));
        JOptionPane.showMessageDialog(null, myGPA);
        
        
    }
}