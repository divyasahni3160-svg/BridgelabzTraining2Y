public class SmartLibraryManagementSystem {

    // ==================== Data Models ====================

    static class Book {
        int bookId;
        String title;
        String author;
        double price;

        public Book(int bookId, String title, String author, double price) {
            this.bookId = bookId;
            this.title = title;
            this.author = author;
            this.price = price;
        }

        @Override
        public String toString() {
            return "[" + bookId + "] " + title + " (Rs. " + price + ")";
        }
    }

    // Node for Singly Linked List (Tasks 1 & 2)
    static class BookNode {
        Book data;
        BookNode next;

        public BookNode(Book data) {
            this.data = data;
            this.next = null;
        }
    }

    // Node for Doubly Linked List (Task 3)
    static class HistoryNode {
        Book data;
        HistoryNode prev;
        HistoryNode next;

        public HistoryNode(Book data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    // ==================== Task 1: Singly Linked List ====================
    // Remove duplicate books from a sorted SLL in-place in O(1) auxiliary space
    public static BookNode removeDuplicates(BookNode head) {
        BookNode current = head;
        while (current != null && current.next != null) {
            if (current.data.bookId == current.next.data.bookId) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        return head;
    }

    public static void displayCatalog(BookNode head) {
        System.out.print("Unique Catalog:\n");
        BookNode current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    // ==================== Task 2: Recursion ====================
    // Recursively search books by partial title (case-insensitive) and return match count
    public static int searchByTitleRecursive(BookNode head, String query) {
        if (head == null) {
            return 0;
        }

        int currentMatch = 0;
        if (head.data.title != null && query != null &&
                head.data.title.toLowerCase().contains(query.toLowerCase())) {
            System.out.println("Found: " + head.data);
            currentMatch = 1;
        }

        return currentMatch + searchByTitleRecursive(head.next, query);
    }

    // ==================== Task 3: Doubly Linked List ====================
    static class ReadingHistory {
        private HistoryNode head;
        private HistoryNode tail;

        public ReadingHistory() {
            this.head = null;
            this.tail = null;
        }

        // Insert viewed book at the end in O(1) time
        public void addHistory(Book book) {
            HistoryNode newNode = new HistoryNode(book);
            if (head == null) {
                head = tail = newNode;
                return;
            }
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }

        // Delete node matching bookId, handling head, tail, and middle cases
        public boolean removeHistory(int bookId) {
            HistoryNode current = head;
            while (current != null) {
                if (current.data.bookId == bookId) {
                    if (current == head && current == tail) {
                        head = tail = null;
                    } else if (current == head) {
                        head = head.next;
                        head.prev = null;
                    } else if (current == tail) {
                        tail = tail.prev;
                        tail.next = null;
                    } else {
                        current.prev.next = current.next;
                        current.next.prev = current.prev;
                    }
                    return true;
                }
                current = current.next;
            }
            return false;
        }

        // Oldest to newest
        public void displayForward() {
            System.out.print("History (Forward): ");
            HistoryNode current = head;
            while (current != null) {
                System.out.print(current.data);
                if (current.next != null) {
                    System.out.print(" <-> ");
                }
                current = current.next;
            }
            System.out.println();
        }

        // Newest to oldest
        public void displayBackward() {
            System.out.print("History (Backward): ");
            HistoryNode current = tail;
            while (current != null) {
                System.out.print(current.data);
                if (current.prev != null) {
                    System.out.print(" <-> ");
                }
                current = current.prev;
            }
            System.out.println();
        }
    }

    // ==================== Task 4: Stack (Linked List) ====================
    static class ReturnStack {
        private static class StackNode {
            Book data;
            StackNode next;

            StackNode(Book data) {
                this.data = data;
                this.next = null;
            }
        }

        private StackNode top;

        public ReturnStack() {
            this.top = null;
        }

        // Push in O(1) time
        public void returnBook(Book book) {
            StackNode newNode = new StackNode(book);
            newNode.next = top;
            top = newNode;
        }

        // Pop in O(1) time
        public Book processReturn() {
            if (top == null) {
                System.out.println("Drop-box is empty");
                return null;
            }
            Book popped = top.data;
            top = top.next;
            return popped;
        }

        // Peek in O(1) time
        public Book peekTopReturn() {
            if (top == null) {
                System.out.println("Drop-box is empty");
                return null;
            }
            return top.data;
        }
    }

    // ==================== Task 5: Queue (Linked List) ====================
    static class ReservationQueue {
        private static class QueueNode {
            String studentName;
            QueueNode next;

            QueueNode(String studentName) {
                this.studentName = studentName;
                this.next = null;
            }
        }

        private QueueNode front;
        private QueueNode rear;

        public ReservationQueue() {
            this.front = null;
            this.rear = null;
        }

        // Enqueue in O(1) time
        public void joinWaitlist(String studentName) {
            QueueNode newNode = new QueueNode(studentName);
            if (rear == null) {
                front = rear = newNode;
                return;
            }
            rear.next = newNode;
            rear = newNode;
        }

        // Dequeue in O(1) time
        public String allocateBook() {
            if (front == null) {
                return null;
            }
            String allocatedStudent = front.studentName;
            front = front.next;
            if (front == null) {
                rear = null;
            }
            return allocatedStudent;
        }

        public void displayWaitlist() {
            System.out.print("Current Waitlist: ");
            QueueNode current = front;
            while (current != null) {
                System.out.print(current.studentName);
                if (current.next != null) {
                    System.out.print(" -> ");
                }
                current = current.next;
            }
            System.out.println();
        }
    }

    // ==================== Sample Test Case Execution ====================
    public static void main(String[] args) {
        Book b101a = new Book(101, "Data Structures", "Mark", 400.0);
        Book b101b = new Book(101, "Data Structures", "Mark", 400.0);
        Book b102 = new Book(102, "Java Basics", "James", 300.0);
        Book b103 = new Book(103, "Python Guide", "Guido", 600.0);
        Book b104 = new Book(104, "Database Systems", "Raghu", 500.0);
        Book b105 = new Book(105, "Computer Networks", "Andrew", 700.0);

        // Build initial sorted SLL with duplicate 101
        BookNode head = new BookNode(b101a);
        head.next = new BookNode(b101b);
        head.next.next = new BookNode(b102);
        head.next.next.next = new BookNode(b103);
        head.next.next.next.next = new BookNode(b104);
        head.next.next.next.next.next = new BookNode(b105);

        // Task 1
        System.out.println("1. After Task 1 (Remove Duplicates - SLL):");
        head = removeDuplicates(head);
        displayCatalog(head);
        System.out.println();

        // Task 2
        System.out.println("2. After Task 2 (Recursive Search for \"data\"):");
        System.out.println("Recursive Search Results for 'data':");
        int matches = searchByTitleRecursive(head, "data");
        System.out.println("Total Matches Found: " + matches);
        System.out.println();

        // Task 3
        System.out.println("3. After Task 3 (Browsing History - DLL):");
        ReadingHistory history = new ReadingHistory();
        history.addHistory(b101a);
        history.addHistory(b102);
        history.addHistory(b104);
        history.removeHistory(102);
        history.displayForward();
        history.displayBackward();
        System.out.println();

        // Task 4
        System.out.println("4. After Task 4 (Book Return Drop-Box - Stack):");
        ReturnStack dropBox = new ReturnStack();
        dropBox.returnBook(b101a);
        dropBox.returnBook(b103);
        dropBox.returnBook(b105);
        System.out.println("Top of Drop-Box: " + dropBox.peekTopReturn());
        System.out.println("Processed Return: " + dropBox.processReturn());
        System.out.println("Next Top of Drop-Box: " + dropBox.peekTopReturn());
        System.out.println();

        // Task 5
        System.out.println("5. After Task 5 (Reservation Waitlist - Queue):");
        ReservationQueue waitlist = new ReservationQueue();
        waitlist.joinWaitlist("Aarav");
        waitlist.joinWaitlist("Priya");
        waitlist.joinWaitlist("Rohan");
        System.out.println("Allocated book to: " + waitlist.allocateBook());
        waitlist.displayWaitlist();
    }
}
