// base class
class Employee{
	protected String name;
	protected double salary;

	public Employee(String name, double salary) {
        	this.name = name;
        	this.salary = salary;
    }
}

//subclass 

class Manager extends Employee{

	public Manager(String name, double salary){
		super(name, salary);
	}

	void displayInfo(){
		System.out.println("Manager Name :" +this.name);
		System.out.println("Manager Salary :" +this.salary);
	}

}


public class  EmployeeWithProtected{
    public static void main(String[] args) {
		Manager E = new Manager("Aby", 12000);
		E.displayInfo();  // works fine
	}
}