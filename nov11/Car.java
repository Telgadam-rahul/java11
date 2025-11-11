
public class Car {

    String brandname;
    double price;
}
class  showroom{
    public void displaycar(Car c){
System.out.println("brand:"+c.brandname);
System.out.println("rate:"+c.price);
    }
    public static void main(String[] args) {
        Car car1= new Car();
        car1.brandname="TESLA";
        car1.price=75000.5;
        showroom s = new showroom();
        s.displaycar(car1);
       }
}   
    
