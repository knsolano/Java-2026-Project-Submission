package com.studyguide.grade_tracker;


public class HonorsStudent extends Student {

	public HonorsStudent(String firstName, String lastName, String studentID,
			int score1, int score2, int score3) {

super(firstName, lastName, studentID, score1, score2, score3);
	}

@Override
// Overriding calculations from students for honors
public char getLetterGrade() {
	double average = getAverage();
	
	if (average >= 95)
		return 'A';
	else if (average >= 85)
		return 'B';
	else if (average >= 75)
		return 'C';
	else if (average >= 65)
		return 'D';
	else 
		return 'F';
}
@Override

public void displayInfo() {
	System.out.println("HONORS STUDENTS");
	super.displayInfo();
}

}