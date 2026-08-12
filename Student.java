package com.student;

	public class Student {

	    // Instance Variables
	    private int id;
	    private String name;
	    private int age;
	    private String course;
	    private int marks;

	    // Default Constructor
	    public Student() {

	    }

	    // Parameterized Constructor
	    public Student(int id, String name, int age, String course, int marks) {
	        this.id = id;
	        this.name = name;
	        this.age = age;
	        this.course = course;
	        this.marks = marks;
	    }

	    // Getter Methods
	    public int getId() {
	        return id;
	    }

	    public String getName() {
	        return name;
	    }

	    public int getAge() {
	        return age;
	    }

	    public String getCourse() {
	        return course;
	    }

	    public int getMarks() {
	        return marks;
	    }

	    // Setter Methods
	    public void setId(int id) {
	        this.id = id;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public void setAge(int age) {
	        this.age = age;
	    }

	    public void setCourse(String course) {
	        this.course = course;
	    }

	    public void setMarks(int marks) {
	        this.marks = marks;
	    }
	}
