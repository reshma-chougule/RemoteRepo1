package ClassPractice;

abstract class Shape {

	String color;
	public Shape(String col)
	{
		color = col;
	}
	public void display() { 
		System.out.println("color="+color+" from shape class");
	}
	abstract void draw();
}

class Triangle extends Shape {

	int base;
	int height;
	public Triangle(int base, int height,String color) {
		super(color);
		this.base=base;
		this.height=height;
	}
	void draw()
	{
		System.out.println(base*height);
		System.out.println(color);
	}
	
}

public class Shape1{
	public static void main(String[] args) {
		Triangle triangle=new Triangle(10,20,"red");
		triangle.display();
		triangle.draw();
	}
}


