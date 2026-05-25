// Online Java - IDE, Code Editor, Compiler

// Online Java is a quick and easy tool that helps you to build, compile, test your programs online.

// Write your Java code here
import java.util.ArrayList;
import java.util.List;


public class Main {
public static void main(String[] args) {
System.out.println("- - -- - -- - Student Management Portal- -- -- - - ");

student s1 = new student(101, "Kishan Pandit" , 22, "Science", 87.00); 
student s2 = new student(102, "Kush" , 23, "Math", 77.00);
student s3 = new student(103, "Luv" , 23, "English", 90.00);
student s4 = new student(104, "Sankar" , 24, "Social", 81.00);
student s5 = new student(105, "Prazual" , 22, "Nepali", 99.00);
student s6 = new student(106, "Jimmy" , 22, "Economics", 67.00);


//System.out.println("First student name is " +s1.getName() + " score " + s1.getGrade() + ".");
List<student> studentList = new ArrayList<>(); 
studentList.add(s1);
studentList.add(s2);
studentList.add(s3);
studentList.add(s4);
studentList.add(s5);
studentList.add(s6);

System.out.println("\n -: All Student List :-");
for(student s : studentList){
    System.out.println(s);
}

System.out.println("\n : Grade Report : ");
for(student s : studentList){
    System.out.println("Student Name -  " + s.getName() + "  Grade - " + s.getGrade());
}

//System.out.println("\n-- Update Kishan's Marks --");
//s1.setMarks(100.0);
//System.out.println(s1);


//Finding Toper from Student List.
System.out.println("\n -- Topper Student --");
findTopper(studentList); // calling a separate static method



}



//STATIC method
static void findTopper(List<student> stulist){
    student topper = stulist.get(0);
    
    for(student s : stulist){
        if(s.getMarks() > topper.getMarks()){
            topper = s;
        }
    }
    
    System.out.println("Name: " + topper.getName() + " Grade: " + topper.getGrade());
}
}