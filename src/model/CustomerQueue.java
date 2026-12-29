package model;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
/** FIFO queue of customers waiting to collect parcels. */
public class CustomerQueue {
    private final Queue<Customer> queue = new LinkedList<>();

    public void enqueue(Customer customer) {
        if (customer == null)throw new IllegalArgumentException("Customer must not be null");
        queue.add(customer);
    }

    public Customer dequeue() {
        return queue.poll();
    }

    public Customer peek() {
        return queue.peek();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public int size() {
        return queue.size();
    }

    public boolean removeBySequenceNumber(int sequenceNumber) {
        Iterator<Customer> it = queue.iterator();
        while (it.hasNext()) {
            if (it.next().getSequenceNumber() == sequenceNumber) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    public List<Customer> getQueueSnapshot() {
        return Collections.unmodifiableList(new ArrayList<Customer>(queue));
    }
}
