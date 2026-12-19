package com.studyguide.grade_tracker;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.scene.control.TextArea;

public class StudentGradeTracker extends Application {
	
	private Student[] students = new Student[50];
	private int studentCount = 0;
	
	private TextField txtFirstName = new TextField();
	private TextField txtLastName = new TextField();
	private TextField txtStudentID = new TextField();
	private TextField txtScore1 = new TextField();
	private TextField txtScore2 = new TextField();
	private TextField txtScore3 = new TextField();

	private TextArea txtOutput = new TextArea();
	
	private CheckBox chkHonors = new CheckBox("Honors Student");

    @Override
    public void start(Stage stage) {
    	
    	GridPane grid = new GridPane();
    	grid.setPadding(new Insets(15));
    	grid.setVgap(10);
    	grid.setHgap(10);
    	
    	grid.setStyle("-fx-background-color: #EAF2F8;");
    	
       // Labels and Text Fields
    	
    	grid.add(createdStyleLabel("First Name:"), 0, 0);
    	grid.add(txtFirstName,  1, 0);
    	
    	grid.add(createdStyleLabel("Last Name:"), 0, 1);
    	grid.add(txtLastName, 1, 1);

    	grid.add(createdStyleLabel("Student ID:"), 0, 2);
    	grid.add(txtStudentID, 1, 2);

    	grid.add(createdStyleLabel("Score 1:"), 0, 3);
    	grid.add(txtScore1, 1, 3);

    	grid.add(createdStyleLabel("Score 2:"), 0, 4);
    	grid.add(txtScore2, 1, 4);

    	grid.add(createdStyleLabel("Score 3:"), 0, 5);
    	grid.add(txtScore3, 1, 5);
    	
    	//Buttons
    	String buttonStyle = "-fx-background-color: #2471A3;" + "-fx-text-fill: white;" + "-fx-font-weight: bold;"
    							+ "-fx-background-radius: 8;" + "-fx-padding: 10;";
    	
    	Button btnAddStudent = new Button("Add Student");
    	grid.add(btnAddStudent, 0, 6);
    	Button btnSearchStudent = new Button("Search Student");
    	grid.add(btnSearchStudent, 1, 6);
    	Button btnDisplayAll = new Button("Display All");
    	grid.add(btnDisplayAll, 0, 7);
    	
    	btnAddStudent.setStyle(buttonStyle);
    	btnSearchStudent.setStyle(buttonStyle);
    	btnDisplayAll.setStyle(buttonStyle);
    
    	Button btnExit = new Button("Exit");
    	grid.add(btnExit,  1,  7);
    	
    	btnExit.setStyle("-fx-background-color: #C0392B;" + "-fx-text-fill: white;" + "-fx-font-weight: bold;" 
    					+ "-fx-background-radius: 8;" + "-fx-padding: 10;" );
    
    	chkHonors.setStyle("-fx-font-family: 'Arial';" + "-fx-font-size: 14px;" + "f-x-font-weight: bold;" + "-fx-text-fill: #154360;");
    	grid.add(chkHonors, 1, 8);
    	
    	txtOutput.setEditable(false);
    	txtOutput.setPrefHeight(200);
    	txtOutput.setPrefWidth(400);
    	txtOutput.setWrapText(true);
    	grid.add(txtOutput,  0,  9, 2, 1);
    	
    	txtOutput.setStyle("-fx-control-inner-background: #FFFFFF;" + "-fx-font-family: 'Consolas';" + "-fx-font-size: 13px;" 
    						+ " -fx-text-fill: #1B2631;" + "-fx-border-color: #AEB6F1;" + "-fx-border-radius: 5;");
    	
    	btnAddStudent.setOnAction(e -> { addStudent(); });
    	btnSearchStudent.setOnAction(e -> { searchStudent(); });
    	btnDisplayAll.setOnAction(e -> { displayAllStudents(); });
    	btnExit.setOnAction(e -> { stage.close(); });
    	
    	Scene scene = new Scene(grid, 450, 550);
    	stage.setTitle("Student Grade Manager");
    	stage.setScene(scene);
    	stage.show();
    }
    
    // Methods
    public Label createdStyleLabel(String text) {
		Label label = new Label(text);
		label.setStyle("-fx-font-family: 'Arial';" + "-fx-font-size: 14px;" + "f-x-font-weight: bold;" + "-fx-text-fill: #154360;");
		return label;
	}
    
    public void addStudent() {
    	if (studentCount >= students.length) {
    		txtOutput.setText("Student storage is now full.");
    		return;
    	}
    	String firstName = txtFirstName.getText().trim();
    	String lastName = txtLastName.getText().trim();
    	String studentID = txtStudentID.getText().trim();
    	
    	if( firstName.isEmpty() || lastName.isEmpty() || studentID.isEmpty()) {
    		txtOutput.setText("Some information is missing, please enter all student information.");
    		return;
    	}
    	try {
    		int score1 = Integer.parseInt(txtScore1.getText().trim());
    		int score2 = Integer.parseInt(txtScore2.getText().trim());
    		int score3 = Integer.parseInt(txtScore3.getText().trim());
    		
    		if (score1 < 0 || score2 < 0 || score3 < 0) {
    			txtOutput.setText("Scores must be at least 0.");
    			return;
    		}
    		
    		Student student;
    		if (chkHonors.isSelected()) {
    			student = new HonorsStudent(firstName, lastName, studentID, score1, score2, score3);
    		} else {
    			student = new Student(firstName, lastName, studentID, score1, score2, score3);
    		}
    		
    		students[studentCount] = student;
    		studentCount++;
    		
    		txtOutput.setText("Student added successfully!");
    		clearFields();
    		
    	} catch(NumberFormatException ex) {
    		txtOutput.setText("Invalid value, enter numerical scores.");
    	}
    }

    public void searchStudent() {
    	String searchID = txtStudentID.getText().trim();
    	
    	if(searchID.isEmpty()) {
    		txtOutput.setText("Please enter a Student ID.");
    		return;
    	}
    	
    	for (int i = 0; i < studentCount; i++) {
    		if (students[i].getstudentID().equals(searchID)) {
    			txtOutput.setText("Student successfully found:\n" + getStudentInfo(students[i]));
    			return;
    		}
    	}
    	txtOutput.setText("Student not found.");
    }
    
    public void displayAllStudents() {
    	if (studentCount == 0) {
    		txtOutput.setText("No students available.");
    		return;
    	}
    	StringBuilder output = new StringBuilder();
    	output.append("ALL STUDENTS\n");
    	
    	for (int i = 0; i < studentCount; i++) {
    		output.append("Student #").append(i + 1).append("\n");
    		output.append(getStudentInfo(students[i]));
    	}
    	txtOutput.setText(output.toString());
    }
    
    public String getStudentInfo(Student student) { 
    	String type = "Regular Student";
    	
    	if (student instanceof HonorsStudent) {
    		type = "Honors Student";
    	}
    	return "Type: " + type + "\nName: " + student.getfirstName() + " " + student.getlastName() + "\nID: " 
    			+ student.getstudentID() + "\nScores: " + student.getscore1() + ", " + student.getscore2()
    			+ ", " + student.getscore3() + "\nAverage: " + student.getAverage() + "\nLetter Grade: "
    			+ student.getLetterGrade() + "\n";
    }
    
    // Clear Fields
    public void clearFields() {
    	txtFirstName.clear();
    	txtLastName.clear();
    	txtStudentID.clear();
    	txtScore1.clear();
    	txtScore2.clear();
    	txtScore3.clear();
    	
    	chkHonors.setSelected(false);
    }
    
    public static void main(String[] args) {
        launch();
    }

}