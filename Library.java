public class Library {
    public static void main(String[] args) {

        Professor prof = new Professor("Dr. Smith");
        Book book = new Book("Java Programming", "James Gosling");

        LibrarySystem system = new LibrarySystem();
        system.checkout(prof, book);
    }
}