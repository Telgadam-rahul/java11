public class book {
    String titlename;
    String authorname;
}
class library{
    public void addBook(book b){
        System.out.println("bookadded:"+b.titlename+b.authorname);
    }
    public static void main(String[] args) {
        book obj = new book();
        obj.titlename="the complete refernce";
        obj.authorname=" by Herbert Schildt";
        library obj1 = new library();
        obj1.addBook(obj);

        

    }

    }

