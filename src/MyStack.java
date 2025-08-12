import java.util.Iterator;
import java.util.LinkedList;
import java.util.Stack;

public class MyStack<E> implements Iterable<E> {

    private LinkedList<E> list;                 // = new LinkedList а можно и так

    MyStack() {
        this.list = new LinkedList<>();         // выделение памяти под list
    }

    // push кладет переданный объект "вверх" или в начало стэка
    public void push(E element) {
        list.add(element);
    }

    // pop возвращает верхний элемент стэка
    public E pop() {
        if (list.isEmpty()) {
            return null;
        }
        E value = list.getLast();
        list.remove(list.size() - 1);
        return value;
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public int size() {
        return list.size();
    }


    @Override
    public Iterator<E> iterator() {
        return new Iter<>(list);
    }

    private static class Iter<E> implements Iterator<E> {
        private int ref;
        private LinkedList<E> list;

        Iter(LinkedList<E> list) {
            this.list = list;
            this.ref = list.size();
        }

        @Override
        public boolean hasNext() {
            return ref != 0;
        }

        @Override
        public E next() {
            ref--;
            return list.get(ref);
        }
    }
}
