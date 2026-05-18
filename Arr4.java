import java.util.Arrays;
class Student{
    int id;
    String name;
    int age;
    int yop;
    String course;
    double percent;

    Student(int id, String name, int age, int yop, String course, double percent){
        this.id = id;
        this.name = name;
        this.age= age;
        this.yop = yop;
        this.course = course;
        this.percent = percent;
    }

    public void displayStudent(){
        System.out.println("Student id :"+id+"\n Name of student :"+name+"\n Age of student :"+age+"\n Year of passout :"+yop+"\n Course :"+course+"\n Percentage :"+percent+"\n");
    }
}
class Arr4{
    public static void main(String [] args){
        Student obj1 = new Student(1, "Mahesh",23,2025,"java full stack", 99);
        Student obj2 = new Student(2, "Ramesh", 24, 2024, "java full stack",68);
        Student obj3 = new Student(3, "Suresh", 25, 2023, "python full stack",78.55);
        Student obj4 = new Student(4, "Rani", 23, 2025, "data analytics",95.44);
        Student obj5 = new Student(5,"Raju", 21, 2027, "java full stack",88.65);

        Student [] stud = {obj1,obj2,obj3,obj4,obj5};

        // sortStudentByAge(stud);
        sortStudentByPercentage(stud);
    }

    // Q1. Sort the element by age in ascending order.
    public static void sortStudentByAge(Student[] stud){
        for(int i=0; i<stud.length-1; i++){
            for(int j=0; j<stud.length-1-i; j++){
                if(stud[j].age > stud[j+1].age){
                    Student temp = stud[j];
                    stud[j] = stud[j+1];
                    stud[j+1] = temp;
                }
            }
        }
        for(Student s: stud){
            s.displayStudent();
        }
    }

    // Q2.sort array by percentage in ascending order.
    public static void sortStudentByPercentage(Student[] stud){
        for(int i=0; i<stud.length-1;i++){
            for(int j=0; j<stud.length-1-i;j++){
                if(stud[j].percent > stud[j+1].percent){
                    Student temp = stud[j];
                    stud[j] = stud[j+1];
                    stud[j+1] = temp;
                }
            }
        }

        for(Student s: stud){
            s.displayStudent();
        }
    }
}