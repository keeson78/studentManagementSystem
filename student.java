public class student{
    
    // FIELDS (instance variables): each Student object will have its own copy
    private int studentId;
    private String name;
    private int age;
    private String course;
    private double marks;
    
    // CONSTRUCTOR: special method that runs automatically when an object is created
    public student (int studentId, String name, int age, String course, double marks) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.course = course;
        this.marks = marks;
    }
    
    // GETTER METHODS: allow reading private fields from outside the class (encapsulation)
    public int getStudentId() {
        return studentId;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public String getCourse(){
        return course;
    }
    public double getMarks(){
        return marks;
    }
    
    // SETTER METHODS: allow modifying private fields in a controlled way (RETURNS NOTHING SO, PUT "Void")
    public void setName(){
        this.name=name; // updates the name field of this object
    }
    public void setMarks(double marks){
        if(marks >= 0 && marks <= 100){
            this.marks=marks;
        }else{
            System.out.println("Invalid Marks!");
        }
    }
    
    
    // BEHAVIOUR METHOD: a method that performs logic using the object's own data
    public String getGrade(){
        if(marks >= 90) return "A+";
        else if (marks >= 80) return "A";
        else if (marks >= 70) return "B+";
        else if (marks >= 60) return "B";
        else if(marks >= 50) return "C+";
        else return "F";
    }
    
    // toString(): called automatically when you print an object; gives a readable summary
    public String toString(){
        return "ID: " + studentId + " Name: " + name + " Age: " + age + " Course: " + course + " Marks: " + marks + " Grade: " + getGrade();
    }

}

















