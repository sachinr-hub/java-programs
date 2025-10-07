import java.util.Scanner;


//base class
class Shape{
	void draw(){
		System.out.println("Drawing shape");
	}		
}

class Circle extends Shape{
	void draw(){
		System.out.println("Drawing Circle ");
	}
}

class Square extends Shape{
	void draw(){
		System.out.println("Drawing Square");
	}
}

class Triangle extends Shape{
	void draw(){
		System.out.println("Drawing Triangle");
	}
}

public class ShapeDraw{
	public static void main(String[] args){
		 Scanner scanner = new Scanner(System.in); 
		   // Displaying menu to the user
        	System.out.println("----- Shape Drawing Menu -----");
        	System.out.println("1. Draw Circle");
        	System.out.println("2. Draw Square");
        	System.out.println("3. Draw Triangle");
        	System.out.print("Enter your choice (1-3): ");

        	int choice = scanner.nextInt(); // Getting the user's choice

        	Shape s; // Reference of type Shape

        	// Deciding which object to create based on user's choice
        	switch (choice) {
            	case 1:
                	s = new Circle();
                	break;
           	case 2:
                	s = new Square();
                	break;
           	case 3:
                	s = new Triangle();
                	break;
            	default:
                	System.out.println("Invalid choice! Drawing default shape.");
                	s = new Shape();
       		 }

       		s.draw(); // Dynamic binding takes place here

        	scanner.close();
    }
}



