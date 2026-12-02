class TaskNode {
    int taskId;
    String taskName;
    int priority;
    String dueDate;
    TaskNode next;

    public TaskNode(int taskId, String taskName, int priority, String dueDate) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.priority = priority;
        this.dueDate = dueDate;
    }
}

public class TaskScheduler {
    private TaskNode head, tail, currentTask;

    // 1. Add at beginning, end, or specific position (1-indexed)
    public void addAtBeginning(int id, String name, int priority, String dueDate) {
        TaskNode newNode = new TaskNode(id, name, priority, dueDate);
        if (head == null) {
            head = tail = currentTask = newNode;
            newNode.next = head;
        } else {
            newNode.next = head;
            head = newNode;
            tail.next = head;
        }
    }

    public void addAtEnd(int id, String name, int priority, String dueDate) {
        TaskNode newNode = new TaskNode(id, name, priority, dueDate);
        if (head == null) {
            head = tail = currentTask = newNode;
            newNode.next = head;
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }
    }

    public void addAtPosition(int position, int id, String name, int priority, String dueDate) {
        if (position <= 1 || head == null) {
            addAtBeginning(id, name, priority, dueDate);
            return;
        }
        TaskNode temp = head;
        for (int i = 1; i < position - 1 && temp.next != head; i++) {
            temp = temp.next;
        }
        if (temp == tail) {
            addAtEnd(id, name, priority, dueDate);
            return;
        }
        TaskNode newNode = new TaskNode(id, name, priority, dueDate);
        newNode.next = temp.next;
        temp.next = newNode;
    }

    // 2. Remove a task by Task ID
    public void removeById(int id) {
        if (head == null) return;
        TaskNode curr = head, prev = tail;

        do {
            if (curr.taskId == id) {
                if (head == tail) {
                    head = tail = currentTask = null;
                } else {
                    if (curr == head) head = head.next;
                    if (curr == tail) tail = prev;
                    if (curr == currentTask) currentTask = curr.next;
                    prev.next = curr.next;
                    tail.next = head;
                }
                curr.next = null;
                return;
            }
            prev = curr;
            curr = curr.next;
        } while (curr != head);
    }

    // 3. View current task and move to next task
    public void viewAndAdvanceTask() {
        if (currentTask == null) {
            System.out.println("No tasks scheduled.");
            return;
        }
        System.out.println("Current Task: [" + currentTask.taskId + "] " + currentTask.taskName +
                           " (Priority: " + currentTask.priority + ", Due: " + currentTask.dueDate + ")");
        currentTask = currentTask.next;
    }

    // 4. Display all tasks starting from head
    public void displayAll() {
        if (head == null) return;
        TaskNode temp = head;
        do {
            System.out.println("ID: " + temp.taskId + ", Name: " + temp.taskName +
                               ", Priority: " + temp.priority + ", Due: " + temp.dueDate);
            temp = temp.next;
        } while (temp != head);
    }

    // 5. Search for a task by Priority
    public void searchByPriority(int priority) {
        if (head == null) return;
        TaskNode temp = head;
        do {
            if (temp.priority == priority) {
                System.out.println("ID: " + temp.taskId + ", Name: " + temp.taskName + ", Due: " + temp.dueDate);
            }
            temp = temp.next;
        } while (temp != head);
    }
}
