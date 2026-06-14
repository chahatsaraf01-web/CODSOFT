import java.util.*;
class ReadMarks{
	public double calculus;
	public double biology;
	public double physics;
	public double Java;
	public double c;
	public double total_Marks;
	public double avg_percentage;
	public String grade;

	public void read(){
		Scanner sc = new Scanner(System.in);
		
		do{
			System.out.println("Enter CALCULUS marks (0-100): ");
			calculus = sc.nextDouble();
		}while(calculus < 0 || calculus > 100);
		
		do{
			System.out.println("Enter BIOLOGY marks (0-100): ");
			biology = sc.nextDouble();
		}while(biology < 0 || biology > 100);
		
		do{
			System.out.println("Enter PHYSICS marks (0-100): ");
			physics = sc.nextDouble();
		}while(physics < 0 || physics > 100);
		
		do{
			System.out.println("Enter JAVA marks (0-100): ");
			Java = sc.nextDouble();
		}while(Java < 0 || Java > 100);
		
		do{
			System.out.println("Enter C PROGRAMMING marks (0-100): ");
			c = sc.nextDouble();
		}while(c < 0 || c > 100);
	}
	
	public void calculate(){
		total_Marks = calculus + biology + physics + Java + c;
		avg_percentage = total_Marks / 5;
		
		if(avg_percentage >= 90 && avg_percentage <= 100)
			grade = "A+";
		else if (avg_percentage >= 80 && avg_percentage < 90)
			grade = "A";
		else if (avg_percentage >= 70 && avg_percentage < 80)
			grade = "B+";
		else if (avg_percentage >= 60 && avg_percentage < 70)
			grade = "B";
		else if (avg_percentage >= 50 && avg_percentage < 60)
			grade = "C";
		else if (avg_percentage >= 40 && avg_percentage < 50)
			grade = "D";
		else
			grade = "Fail";
}

	public void display(){
		System.out.println("Total marks: " + total_Marks);
		System.out.println("Average Percentage: " + avg_percentage + "%");
		System.out.println("Grade obtained: " + grade);
}
}

public class Codsoft_Task2{
	public static void main(String[] args){
		ReadMarks object = new ReadMarks();
		object.read();
		object.calculate();
		object.display();
	}
}