package dsa;

import model.Service;
import java.util.*;

public class ServiceQueue {
    private final Queue<Service> queue = new LinkedList<>();
    public void enqueue(Service service){queue.offer(service);}
    public Service dequeue(){return queue.poll();}
    public Service peek(){return queue.peek();}
    public int size(){return queue.size();}
    public boolean isEmpty(){return queue.isEmpty();}
    public void clear(){queue.clear();}
    public List<Service> asList(){return new ArrayList<>(queue);}
}
