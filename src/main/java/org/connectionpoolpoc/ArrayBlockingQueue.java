package org.connectionpoolpoc;

import java.util.List;

public class ArrayBlockingQueue<T> {
    private int maxSize;
    private List<T> objects;

    public ArrayBlockingQueue(List<T> objects, int maxSize) {
    this.objects = objects;
    this.maxSize = maxSize;
    }

    public void enqueue(T object) throws InterruptedException {
        synchronized (this) {
            while (objects.size() >= maxSize) {
                wait();
            }
            objects.add(object);
            notifyAll();
        }
    }

    public void enqueueWithoutWait(T object) {
        synchronized (this) {
            if (objects.size() < maxSize) {
                objects.add(object);
                notifyAll();
            }
        }
    }

    public T dequeue() throws InterruptedException {
        synchronized (this) {
            while (objects.isEmpty()) {
                wait();
            }

            T object = objects.removeFirst();
            notifyAll();
            return object;
        }
    }

    public int size() {
        return objects.size();
    }
}
