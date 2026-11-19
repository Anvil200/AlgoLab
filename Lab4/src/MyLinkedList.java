public class MyLinkedList {
    private Integer value = null;
    private MyLinkedList next = null;

    public MyLinkedList(Integer value, MyLinkedList next) {
        this.value = value;
        this.next = next;
    }
    public void add(int value) {
        if (this.value == null) {
            this.value = value;
            return;
        }
        MyLinkedList new_list = new MyLinkedList(this.value, this.next);
        this.next = new_list;
        this.value = value;
    }
    public Integer pop() {
        if (this.value == null) return null;

        int value = this.value;
        if (this.next == null) {
            this.value = null;
            return value;
        }
        this.value = this.next.get_val();
        this.next = this.next.get_next();
        return value;
    }
    public MyLinkedList get_next() { return this.next; }
    public Integer get_val() { return this.value; };
}