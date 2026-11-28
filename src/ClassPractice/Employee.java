package ClassPractice;

public class Employee {

	final int emp_id;
	public Employee(int id)
	{
		emp_id=id;
	}
	public void print()
	{
		System.out.println("emp id="+emp_id);
	}
	public static void main(String[] args) {
		Employee employee=new Employee(100);
		employee.print();		
	}

}
