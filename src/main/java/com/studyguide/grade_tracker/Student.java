package com.studyguide.grade_tracker;

public class Student extends Person {
	private String studentID;
	private int score1;
	private int score2;
	private int score3;
		
	public Student(String firstName, String lastName, String studentID,
					int score1, int score2, int score3) {
		
		super(firstName, lastName);
		this.studentID = studentID;
		this.score1 = score1;
		this.score2 = score2;
		this.score3 = score3;
	}

	public String getstudentID() {
		return studentID;
	}
	public int getscore1() {
		return score1;
	}
	public int getscore2() {
		return score2;
	}
	public int getscore3() {
		return score3;
	}
	public double getAverage() {
		return (score1 + score2 + score3) / 3.0;
	}
	public char getLetterGrade() {
		double average = getAverage();
		if (average >= 90)
			return 'A';
		else if (average >= 80)
			return 'B';
		else if (average >= 70)
			return 'C';
		else if (average >= 60)
			return 'D';
		else 
			return 'F';
	}
	
	// Setters
	public void setscore1(int score1) {
		this.score1 = score1;
	}
	public void setscore2(int score2) {
		this.score2 = score2;
	}
	public void setscore3(int score3) {
		this.score3 = score3;
	}
	@Override	// overrides because implementing the abstract method from parent class
	public void displayInfo() {
		System.out.println("Name: " + firstName + " " + lastName);
		System.out.println("ID: " + studentID);
		System.out.println("Scores: " + score1 + ", " + score2 + ", " + score3);
		System.out.println("Average score: " + getAverage());
		System.out.println("Letter grade: " + getLetterGrade());
		
	}

}