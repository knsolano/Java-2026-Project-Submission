package com.studyguide.grade_tracker;

	public abstract class Person {

		protected String firstName;
		protected String lastName;
				
		// Constructor 
		public Person(String firstName, String lastName) {
			this.firstName = firstName;
			this.lastName = lastName;
		}
	
		//Getters
		public String getfirstName() {
			return firstName;
		}
		public String getlastName() {
			return lastName;
		}
		// Abstract Method needed for Abstract Class
		public abstract void displayInfo();	
}