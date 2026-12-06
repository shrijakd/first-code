class Book {
    String bookname;
    String author;
    int price;

    public void bookDetails() {
        System.out.println("Author of the " + "" + this.bookname + "" + " book is : " + "" + this.author + "" + " and price of this book is : " + this.price);
    }

    Book() {

    }

    Book(String bookname, String author) {
        this.bookname =bookname;
        this.author = author;
    }

    Book(String bookname, String author, int price) {
        this.bookname = bookname;
        this.author = author;
        this.price = price;
    }


}
public class oops10 {
    public static void main(String args[]) {
        Book b1 = new Book();
        b1.bookname = "When i'm with you";
        b1.author = "Dev Dutta";
        b1.price = 800;

        Book b2 = new Book("Struggle is a Part of Life", "Shrija Karn");
        b2.price = 1000;

        Book b3 =  new Book("Don't Give up", "Twinkle Das", 1500);
        
        b1.bookDetails();
        b2.bookDetails();
        b3.bookDetails();
    }
}
