public abstract class Date212List {
    protected Date212Node head;
    protected Date212Node last;
    protected int length;

    public Date212List() {
        head = new Date212Node(null);
        last = head;
        length = 0;
    }

    public void append(Date212 date) {
        Date212Node newNode = new Date212Node(date);
        last.next = newNode;
        last = newNode;
        length++;
    }
}
