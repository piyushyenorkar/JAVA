package Question;

public class LibraryManagementSystem {
    //6. Library Management System (Encapsulation, constructors and object interaction)
    //Create Book with ID, title, author and availability. Implement issueBook(), returnBook() and display(). Prevent issuing an already-issued book and returning a book that is already available.
    public static void main(String[] args) {
        Book obj = new Book(1, "PlutoCampus", "Piyush", true);
        obj.issueBook();
        obj.returnBook();
        obj.display();
    }
}
class Book{
    int id;
    String title;
    String author;
    boolean availability;

    Book(int id, String title, String author, boolean availability){
        this.id = id;
        this.title = title;
        this.author = author;
        this.availability = availability;
    }

    void issueBook(){
        if (availability = false){
           System.out.println("Book is already issued");
        }else {
           System.out.println("Book issued to you");
        }
    }

    void returnBook(){
        if (availability = true){
            System.out.println("Book is already available");
        }else {
           System.out.println("Book returned");
        }
    }

    void display() {
        System.out.println(id + " " + title + " by " + author + " Available: " + availability);
    }
}

