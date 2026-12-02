class ItemNode {
    String itemName;
    int itemId;
    int quantity;
    double price;
    ItemNode next;

    public ItemNode(String itemName, int itemId, int quantity, double price) {
        this.itemName = itemName;
        this.itemId = itemId;
        this.quantity = quantity;
        this.price = price;
    }
}

public class InventoryManagementSystem {
    private ItemNode head;

    // 1. Add at beginning, end, or specific position (1-indexed)
    public void addAtBeginning(String name, int id, int qty, double price) {
        ItemNode newNode = new ItemNode(name, id, qty, price);
        newNode.next = head;
        head = newNode;
    }

    public void addAtEnd(String name, int id, int qty, double price) {
        ItemNode newNode = new ItemNode(name, id, qty, price);
        if (head == null) {
            head = newNode;
            return;
        }
        ItemNode temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = newNode;
    }

    public void addAtPosition(int position, String name, int id, int qty, double price) {
        if (position <= 1 || head == null) {
            addAtBeginning(name, id, qty, price);
            return;
        }
        ItemNode temp = head;
        for (int i = 1; i < position - 1 && temp.next != null; i++) {
            temp = temp.next;
        }
        ItemNode newNode = new ItemNode(name, id, qty, price);
        newNode.next = temp.next;
        temp.next = newNode;
    }

    // 2. Remove an item based on Item ID
    public void removeById(int id) {
        if (head == null) return;
        if (head.itemId == id) {
            head = head.next;
            return;
        }
        ItemNode temp = head;
        while (temp.next != null && temp.next.itemId != id) {
            temp = temp.next;
        }
        if (temp.next != null) {
            ItemNode toDelete = temp.next;
            temp.next = toDelete.next;
            toDelete.next = null;
        }
    }

    // 3. Update quantity of an item by Item ID
    public boolean updateQuantity(int id, int newQty) {
        ItemNode item = searchById(id);
        if (item != null) {
            item.quantity = newQty;
            return true;
        }
        return false;
    }

    // 4. Search based on Item ID or Item Name
    public ItemNode searchById(int id) {
        ItemNode temp = head;
        while (temp != null) {
            if (temp.itemId == id) return temp;
            temp = temp.next;
        }
        return null;
    }

    public ItemNode searchByName(String name) {
        ItemNode temp = head;
        while (temp != null) {
            if (temp.itemName.equalsIgnoreCase(name)) return temp;
            temp = temp.next;
        }
        return null;
    }

    // 5. Calculate and display total value of inventory
    public double calculateTotalValue() {
        double total = 0;
        ItemNode temp = head;
        while (temp != null) {
            total += temp.price * temp.quantity;
            temp = temp.next;
        }
        System.out.println("Total Inventory Value: $" + total);
        return total;
    }

    // 6. Sort inventory by Item Name or Price (ascending or descending) using Merge Sort
    public void sort(String criteria, boolean ascending) {
        head = mergeSort(head, criteria, ascending);
    }

    private ItemNode mergeSort(ItemNode node, String criteria, boolean ascending) {
        if (node == null || node.next == null) return node;
        ItemNode middle = getMiddle(node);
        ItemNode nextOfMiddle = middle.next;
        middle.next = null;

        ItemNode left = mergeSort(node, criteria, ascending);
        ItemNode right = mergeSort(nextOfMiddle, criteria, ascending);
        return sortedMerge(left, right, criteria, ascending);
    }

    private ItemNode sortedMerge(ItemNode a, ItemNode b, String criteria, boolean ascending) {
        if (a == null) return b;
        if (b == null) return a;

        int cmp = criteria.equalsIgnoreCase("name")
                ? a.itemName.compareToIgnoreCase(b.itemName)
                : Double.compare(a.price, b.price);

        boolean takeA = ascending ? (cmp <= 0) : (cmp >= 0);
        if (takeA) {
            a.next = sortedMerge(a.next, b, criteria, ascending);
            return a;
        } else {
            b.next = sortedMerge(a, b.next, criteria, ascending);
            return b;
        }
    }

    private ItemNode getMiddle(ItemNode node) {
        ItemNode slow = node, fast = node.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
}
