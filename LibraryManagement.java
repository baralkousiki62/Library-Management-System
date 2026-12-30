import java.util.*;
class LibraryItem {
    String title;
    LibraryItem(String title) { this.title = title; }
    void display() { System.out.println(title); }
}
class Book extends LibraryItem {
    Book(String title) { super(title); }
}
// Iterator Pattern
class LibraryIterator {
    ArrayList<LibraryItem> items;
    int index = 0;
    LibraryIterator(ArrayList<LibraryItem> items) {
        this.items = items;
    }
    boolean hasNext() { return index < items.size(); }
    LibraryItem next() { return items.get(index++); }
}
// Observer Pattern
interface Observer {
    void update(String message);
}
class User implements Observer {
    public void update(String message) {
        System.out.println("Notification: " + message);
    }
}
class Library {
    ArrayList<LibraryItem> items = new ArrayList<>();
    ArrayList<Observer> users = new ArrayList<>();
    void addObserver(Observer o) { users.add(o); }
    void addBook(LibraryItem item) {
        items.add(item);
        for (Observer o : users)
            o.update("New book added: " + item.title);
    }
}
// Decorator Pattern
class PremiumItem extends LibraryItem {
    LibraryItem item;
    PremiumItem(LibraryItem item) {
        super(item.title);
        this.item = item;
    }
    void display() {
        item.display();
        System.out.println("Premium Access Enabled");
    }
}
class Main {
    public static void main(String[] args) {
        Library library = new Library();
        User u = new User();
        library.addObserver(u);
        Book b = new Book("Java Programming");
        library.addBook(b);
        PremiumItem p = new PremiumItem(b);
        p.display();
        LibraryIterator it = new LibraryIterator(library.items);
        while (it.hasNext())
            it.next().display();
    }
}