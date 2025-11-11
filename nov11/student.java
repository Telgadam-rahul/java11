public class student {
    String fieldname;
    int marks;
}
       class raj{
    public static void printdetails(student s){
        System.out.println("Studentname:"+s.fieldname+ "\n"+"studentmarks"+s.marks);  
    }
      public static void main(String[] args) {
        student t1 = new student();
        t1.fieldname="Telgadam Rahul";
        t1.marks=92;
        printdetails(t1);
      }
      }




    


