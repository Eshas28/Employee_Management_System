public class Employee {
    private int id;
    private String name;
    private String email;
    private String department;
    private double salary;
    private String contact;

    public Employee(int id, String name, String email, String department, double salary, String contact) {
        this.id=id;
        this.name=name;
        this.email=email;
        this.department=department;
        this.salary=salary;
        this.contact = contact;
    }

    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }
    public String getDepartment(){
        return department;
    }
    public double getSalary(){
        return salary;
    }
    public String getContact(){
        return contact;
    }


    public void setName(String name){
        this.name=name;

    }
    public void setEmail(String email){
        this.email=email;
    }
    public void setDepartment(String department){
        this.department=department;
    }
    public void setSalary(double salary){
        this.salary=salary;
    }
    public void setContact(String contact){
        this.contact=contact;
    }
    public void display(){
        System.out.println("****************************");
        System.out.println("Employee id:"+id);
        System.out.println("Employee name:"+name);
        System.out.println("Employee email:"+email);
        System.out.println("Employee department:"+department);
        System.out.println("Employee salary:"+salary);
        System.out.println("Employee contact:"+contact);
        System.out.println("*****************************");

    }



}
