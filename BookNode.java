class BookNode {
    String title;
    String author;
    String genre;
    int bookId;
    boolean isAvailable;
    BookNode prev, next;

    public BookNode(String title, String author, String genre, int bookId, boolean isAvailable) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.bookId = bookId;
        this.isAvailable = isAvailable;
    }
}

public class LibraryManagementSystem {
    private BookNode head, tail;
    private int count = 0;

    // 1. Add a new book at beginning, end, or specific position (1-indexed)
    public void addAtBeginning(String title, String author, String genre, int id, boolean available) {
        BookNode newNode = new BookNode(title, author, genre, id, available);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        count++;
    }

    public void addAtEnd(String title, String author, String genre, int id, boolean available) {
        BookNode newNode = new BookNode(title, author, genre, id, available);
        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        count++;
    }

    public void addAtPosition(int position, String title, String author, String genre, int id, boolean available) {
        if (position <= 1 || head == null) {
            addAtBeginning(title, author, genre, id, available);
            return;
        }
        BookNode temp = head;
        for (int i = 1; i < position - 1 && temp.next != null; i++) {
            temp = temp.next;
        }
        if (temp == tail) {
            addAtEnd(title, author, genre, id, available);
            return;
        }
        BookNode newNode = new BookNode(title, author, genre, id, available);
        newNode.next = temp.next;
        newNode.prev = temp;
        temp.next.prev = newNode;
        temp.next = newNode;
        count++;
    }

    // 2. Remove a book by Book ID
    public void removeById(int id) {
        BookNode temp = head;
        while (temp != null && temp.bookId != id) {
            temp = temp.next;
        }
        if (temp == null) return;

        if (temp == head) head = head.next;
        if (temp == tail) tail = tail.prev;
        if (temp.prev != null) temp.prev.next = temp.next;
        if (temp.next != null) temp.next.prev = temp.prev;
        temp.prev = temp.next = null;
        count--;
    }

    // 3. Search for a book by Book Title or Author
    public void searchByTitleOrAuthor(String query) {
        BookNode temp = head;
        while (temp != null) {
            if (temp.title.equalsIgnoreCase(query) || temp.author.equalsIgnoreCase(query)) {
                System.out.println("[" + temp.bookId + "] " + temp.title + " by " + temp.author +
                                   " (" + temp.genre + ") - Available: " + temp.isAvailable);
            }
            temp = temp.next;
        }
    }

    // 4. Update a book's Availability Status
    public boolean updateAvailability(int id, boolean isAvailable) {
        BookNode temp = head;
        while (temp != null) {
            if (temp.bookId == id) {
                temp.isAvailable = isAvailable;
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    // 5. Display all books in forward and reverse order
    public void displayForward() {
        BookNode temp = head;
        while (temp != null) {
            System.out.println("[" + temp.bookId + "] " + temp.title + " - " + temp.author + " | Available: " + temp.isAvailable);
            temp = temp.next;
        }
    }

    public void displayReverse() {
        BookNode temp = tail;
        while (temp != null) {
            System.out.println("[" + temp.bookId + "] " + temp.title + " - " + temp.author + " | Available: " + temp.isAvailable);
            temp = temp.prev;
        }
    }

    // 6. Count total number of books in the library
    public int countBooks() {
        return count;
    }
}
