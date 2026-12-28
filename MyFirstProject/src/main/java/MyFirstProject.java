// This is how you create a line comment


public class MyFirstProject { // this is the class header
    
/* 
    the word class indicates that this is a Java program
    the word class is mandatory
    MyFirstProject but is the identifier (a.k.a. the class name)
    public is the access identifier
    
*/

    public static void main(String[] args) {
        // the above is the method declaration
        // static means this method does not return any object
        // void means this method does not return any value
        // void is the return type - in this case no return
        
        double myGPA = 3.8;
        System.out.println("Hello World!");
        System.out.println("Your GPA is " + myFirstMethod() + " or " + myGPA);
        
    }
    public static int myFirstMethod () 
    {
        // the parenthesis () will contain the argument list
        
        int myGPA = 4; // a statement or command - the instruction
        return myGPA;
        
    }
}
