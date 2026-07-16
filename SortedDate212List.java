public class SortedDate212List extends Date212List {
    public SortedDate212List() {
        super();
    }

    public void add(Date212 date) {
        Date212Node newNode = new Date212Node(date);
        Date212Node current = head;

        while (current.next != null && date.toString().compareTo(current.next.data.toString()) > 0) {
            current = current.next;
        }

        newNode.next = current.next;
        current.next = newNode;
        if (current == last) {
            last = newNode;
        }

        length++;
    }
}
