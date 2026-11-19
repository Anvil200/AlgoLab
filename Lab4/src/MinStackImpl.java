public class MinStackImpl implements MinStack<Integer>{

    MyLinkedList items;
    MyLinkedList mins;

    public MinStackImpl() {
        this.items = new MyLinkedList(null, null);
        this.mins = new MyLinkedList(null, null);
    }
    @Override
    public void push(Integer value) {
        if (value == null) return;
        this.items.add(value);
        if (this.mins.get_val() != null) {
            this.mins.add(Math.min(value, this.mins.get_val()));
        } else {
            this.mins.add(value);
        }
    }

    @Override
    public Integer pop() {
        this.mins.pop();
        return this.items.pop();
    }

    @Override
    public Integer top() {
        return items.get_val();
    }

    @Override
    public Integer min() {
        return mins.get_val();
    }
}
