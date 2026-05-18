class Emp{
    int id;
    String name;
    int sal;
    String job;
    int yoe;

    Emp(int id, String name, int sal, String job, int yoe){
        this.id = id;
        this.name = name;
        this.sal = sal;
        this.job = job;
        this.yoe = yoe;
    }

    public void displayEmp(){
        System.out.println("id of Employee : "+id+
            "\n Name of Employee : "+name+
            "\n Salary of Employee : "+sal+
            "\n Job : "+job+
            "\n Year of Experience : "+yoe+
            "\n "
        );
    }
}
class Employee{
    public static void main(String[] args){
        Emp e1 = new Emp(1, "Ramesh", 30000, "Developer", 3);
        Emp e2 = new Emp(2, "Suresh", 40000, "Senior Developer", 4);
        Emp e3 = new Emp(3, "Mahesh", 100000, "Manager", 10);
        Emp e4 = new Emp(4, "Rani", 10000, "Fresher Developer", 1);
        Emp e5 = new Emp(5, "Raju", 20000, "Hr", 2);

        Emp[] emp = {e1,e2,e3,e4,e5};

        // sortBySal(emp);
        sortByExperience(emp);
    }

    // Q1.sort the Employee by Salary
    public static void sortBySal(Emp[] emp){
        for(int i= 0; i<emp.length-1; i++){
            for(int j=0; j<emp.length-1-i; j++){
                if(emp[j].sal > emp[j+1].sal){
                    Emp temp = emp[j];
                    emp[j] = emp[j+1];
                    emp[j+1] =  temp;
                }
            }
        }
        for(Emp e : emp){
            e.displayEmp();
        }
    }

    // Q2. sort the Employee by Experience
    public static void sortByExperience(Emp[] emp){
        for(int i = 0; i<emp.length-1; i++){
            for(int j = 0; j< emp.length-1-i; j++){
                if(emp[j].yoe > emp[j+1].yoe){
                    Emp temp = emp[j];
                    emp[j] = emp[j+1];
                    emp[j+1] = temp;
                }
            }
        }
        for(Emp e : emp){
            e.displayEmp();
        }
    }
}