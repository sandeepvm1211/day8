package day8;
import java.util.*;
public class demo10 {
	String name;
	int age;
	int salary;
	static String company="ABC Company";
	demo10(String name,int age,int salary) {
		this.name=name;
		this.age=age;
		this.salary=salary;
	}
	void display() {
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("Salary: "+salary);
		System.out.println("Company: "+company);
		System.out.println();
	}
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter number of employees: ");
		int n=sc.nextInt();
		sc.nextLine();
		ArrayList<demo10> list=new ArrayList<>();
		for(int i=1;i<=n;i++) {
			System.out.println("Enter Employee "+i+" Details:");
			System.out.print("Enter name: ");
			String name=sc.nextLine();
			System.out.print("Enter age: ");
			int age=sc.nextInt();
			System.out.print("Enter salary: ");
			int salary=sc.nextInt();
			sc.nextLine();
			demo10 e=new demo10(name,age,salary);
			list.add(e);
		}
		list.sort(new Comparator<demo10>() {
			public int compare(demo10 e1,demo10 e2) {
				return Integer.compare(e1.salary,e2.salary);
			}
		});
		System.out.println("\nSorted by Salary:");
		for(demo10 e:list) {
			e.display();
		}
		sc.close();
	}
}