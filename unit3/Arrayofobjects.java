class student{
	public int roll_no;
	public String name;
	student(int roll_no,String name){
		this.roll_no=roll_no;
		this.name=name;
	}
}
public class Arrayofobjects{
	public static void main(String[] args){
		//declare an Array of students
		student[] arr;
		//allocating memory for 5 objects of type student
		arr=new student[5];
		//initialize the elements of the array
		arr[0]=new student(1,"aman");
		arr[1]=new student(2,"vaibhav");
		arr[2]=new student(3,"shikar");
		arr[3]=new student(4,"dharmesh");
		arr[4]=new student(5,"mohit");

		//accessing the elements of the specified array
		for(int i=0;i<arr.length;i++)
		    System.out.println("element at"+i+":{"+arr[i].roll_no +" "+arr[i].name+"}");
	}
}

