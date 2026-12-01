package Palindrome;



import java.util.Scanner;

public class Labque {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your name : ");
		 String studentName=sc.nextLine();
		 System.out.println("Enter ROll Number : ");
		 int rollNumber=sc.nextInt();
		 sc.nextLine();
		 System.out.println("Enter Course Name : ");
		 String course=sc.nextLine();
		 System.out.println("Enter your Marks : ");
		 int marks=sc.nextInt();
		 System.out.println("Enter Grade : ");
		 char grade=sc.next().charAt(0);

		 Student s1=new Student(studentName, rollNumber, course);
		 Student s2=new Student(studentName, rollNumber, course,marks);
		 Student s3=new Student(studentName, rollNumber, course,marks,grade);
		 s1.calculateGrade();
		s2. calculateGrade();
		//s3 .calculateGrade();
		s1.display();
		s2.display();
		s3.display();
	}}
	class Student{
		public String studentName;
		public int rollNumber;
		public String course;
		public int marks;
		public char grade;
		Student(String studentName,int rollNumber,String course){
	
			this.studentName = studentName;
			this.rollNumber = rollNumber;
			this.course = course;
			
		}
		Student(String studentName,int rollNumber,String course, int marks){
			this.studentName = studentName;
			this.rollNumber = rollNumber;
			this.course = course;
			this.marks = marks;
			
		}
		 Student(String studentName,int rollNumber,String course, int marks,char grade){
           	this.studentName = studentName;
			this.rollNumber = rollNumber;
			this.course = course;
			this.marks = marks;
			this.grade = grade;
		}
		 public void calculateGrade() {

		        if (marks >= 90 && marks <= 100) {
		            grade = 'A';
		        }
		        else if (marks >= 75) {
		            grade = 'B';
		        }
		        else if (marks >= 60) {
		            grade = 'C';
		        }
		        else if (marks >= 40) {
		            grade = 'D';
		        }
		        else {
		            grade = 'F';
		        }
		    }
		 public void display()
		 {
			 System.out.println("Name : "+studentName);
			 System.out.println("Roll Number : "+rollNumber);
			 System.out.println("Course : "+course);
			 System.out.println("Marks : "+marks);
			 System.out.println("Grade : "+grade);
		 }
		}
		





