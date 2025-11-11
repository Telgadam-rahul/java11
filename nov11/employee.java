public class employee {
    String name;
    double salary;
}
class company{
    public void increasesalary(employee e){
        e.salary = (e.salary+e.salary *10/100);
    }
    public static void main(String[] args) {
        employee obj = new employee();
        obj.name="teja";
        obj.salary=50000;
        company raj = new company();
        raj.increasesalary(obj);
        System.out.println(obj.name+"\n"+obj.salary);



        
        
    }


    }

    

