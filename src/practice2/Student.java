package practice2;

public class Student {
	String name;
	String ID;
	int age;
	
	public void SetName(String name) throws Exception {
		if(name==null) {
			throw new Exception("the name cant be null");
		}
		this.name=name;
	}
	
	public String GetName(String name) {
		return name;
	}
	
	public void SetID(String ID) {
		this.ID=ID;
	}
	
	public String GetID(String ID) {
		return ID;
	}
	
	public void SetAge(int age) throws Exception{
		if(age<0) {
			throw new Exception("the age cant be negative");
		}
		this.age=age;
	}
	
	public int GetAge(int age) {
		return age;
	}
	
	public Student(String name,String ID,int age) throws Exception {
		SetName(name);
		this.ID=ID;
		SetAge(age);
	}
	
	public String toString() {
		return ("student name: "+name+" student id: "+ID+" student age: "+age);
	}
	

}
