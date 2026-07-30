import java.sql.SQLOutput;
import java.util.*;

class Book{

    String title;
    String author;
    String genre;

    boolean isAvailable;

    Book(String title,String author,String genre ){
        this.title = title;
        this.author = author;
        this.genre = genre;

        this.isAvailable = true;
    }
}

class Member{

    String username;

    List<Book> borrowedBook;

    Member(String username){
        this.username = username;
        this.borrowedBook = new ArrayList<>();
    }

    boolean borrowBook(Book book){
        if(borrowedBook.size() < 5 && book.isAvailable){
            borrowedBook.add(book);
             book.isAvailable = false;
             return true;
        }
        return false;
    }

    void returnBook(Book book){
        borrowedBook.remove(book);
        book.isAvailable =true;
    }
}

public  class Main{
    static  Scanner scanner = new Scanner(System.in);

    static List<Book> books = new ArrayList<>();

    static List<Member> members = new ArrayList<>();

    static Member loggedInMember = null;

    static final String adminUsername = "admin";

    static  final String adminPassword = "password";

    public static void main(String[] args){
        books.add(new Book("Science","John deo","Educational"));
        books.add(new Book("Social Studies","Jana smith","Educational"));

        while (true){
            System.out.print("Enter role(admin/user): ");
            String role = scanner.nextLine();

            if (role.equals("admin")){
                loginAsAdmin();
            } else if (role.equals("user")) {
                loginAsUser();
            }
            else {
                System.out.println("Invalid role.please try again...");
            }
        }
    }

    private static void loginAsAdmin(){
        System.out.print("Enter Username:");
        String username = scanner.nextLine();
        System.out.print("Enter Password:");
        String password = scanner.nextLine();

        if(username.equals(adminUsername) && password.equals(adminPassword)){
            System.out.println("logged in admin.");
            adminMenu();
        }
        else{
            System.out.println("Invalid admin creation . does not open user...");
        }
    }

    private static void loginAsUser(){
        System.out.print("Enter username:");
        String username = scanner.nextLine();

        loggedInMember = findOrCreateMember(username);
        System.out.println("Logged as user");
        userMenu();
    }

    private static Member findOrCreateMember( String username){
        for (Member member : members){
            if(member.username.equals(username)) {
                return member;
            }
        }
        Member newMemeber = new Member(username);
        members.add(newMemeber);
        return newMemeber;
    }


    private static void adminMenu(){
        while (true){
            System.out.println("\n Library Management System");
            System.out.println("1. Add Book");
            System.out.println("2. Update Book");
            System.out.println("3 Remove Book");
            System.out.println("4. Add Member");
            System.out.println("5. Display All Book");
            System.out.println("6. Display All Member");
            System.out.println("7. Exit");

            System.out.println("Enter your choice:");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice){
                case 1: addBook(); break;
                case 2: updateBook(); break;
                case 3: removeBook(); break;
                case 4: addMember(); break;
                case 5: displayAllBooks(); break;
                case 6: displayAllMembers(); break;
                case 7:return;
                default:
                    System.out.println("Invalid choice.please try again!");
            }
        }
    }

    private static void userMenu(){
        while (true){
            System.out.println("\n Library Management System ");
            System.out.println("1. Borrow Book");
            System.out.println("2. Return Book");
            System.out.println("3. Display all Books");
            System.out.println("4. Display all Members");
            System.out.println("5. Exit");

            System.out.print("Enter your choice:");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice){
                case 1: borrowBook(); break;
                case 2: returnBook(); break;
                case 3: displayAllBooks(); break;
                case 4:displayAllMembers(); break;
                case 5: return;
                default:
                    System.out.println("Invalid input. please try again");
            }
        }
    }

    private static void addBook(){
        System.out.print("Enter Book Title:");
        String title =scanner.nextLine();
        System.out.print("Enter Book Author: ");
        String author = scanner.nextLine();
        System.out.print("Enter Book Genre:");
        String genre = scanner.nextLine();

        books.add(new Book(title , author , genre));
        System.out.println("Book Added Successfully");
    }

    private static void updateBook(){
        System.out.print("Enter book title to update:");
        String title = scanner.nextLine();

        Book book = findBookByTitle(title);

        if (book != null){
            System.out.print("Enter new author:");
            String author = scanner.nextLine();
            System.out.print("Enter new genre:");
            String genre = scanner.nextLine();
            System.out.println("Book added successfully...");
        }
        else{
            System.out.println("Book not found.");
        }
    }

    private static void removeBook(){
        System.out.print("Enter book title to remove:");
        String title = scanner.nextLine();

        Book book = findBookByTitle(title);

        if(book != null){
            books.remove(book);
            System.out.println("Book removed successfully");
        }
        else{
            System.out.println("Book not found...");
        }
    }

    private static  Book findBookByTitle(String title){
        for (Book book : books){
            if(book.title.equalsIgnoreCase(title));
            return book;
        }
        return null;
    }

    private static void addMember(){
        System.out.print("Enter member username:");
        String username = scanner.nextLine();

        members.add(new Member(username));
        System.out.println("Member added successfully.");
    }
    private static void borrowBook(){
        System.out.print("Enter book title to borrow:");
        String title = scanner.nextLine();

        Book book =findBookByTitle(title);

        if(book != null && loggedInMember.borrowBook(book)){
            System.out.println("book borrowed successfully.");
        }
        else {
            System.out.println("Book not unavailable or borrow limit reached");
        }
    }

    private static void returnBook(){
        System.out.print("Enter book title to return:");
        String title =scanner.nextLine();


        Book book = findBookByTitle(title);

        if(book != null && !book.isAvailable){
            loggedInMember.borrowBook(book);
            System.out.println("Book return successfully...");
        }
        else {
            System.out.println("Book not found or it wasn't borrowed...");
        }
    }

    private static void displayAllBooks(){
        if(books.isEmpty()){
            System.out.println("Book not available");
        }
        else{
            System.out.println("\nList of Book:");
            for (Book book: books){
                System.out.println("Title: "+ book.title + ", Author: "+ book.author + ", Genre: "+book.genre + ", Available:"+ book.isAvailable);
            }
        }
    }


    private static void displayAllMembers(){
        if(books.isEmpty()){
            System.out.println("No Members Exist");
        }
        else{
            System.out.println("\nList of Members:");
            for (Member member :members){
                System.out.println("Username: "+ member.username + ", Borrowed Book:" + member.borrowedBook.size());
            }
        }
    }

}