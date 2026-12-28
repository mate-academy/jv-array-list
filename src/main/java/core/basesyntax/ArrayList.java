package core.basesyntax;

import java.util.NoSuchElementException;

public class ArrayList<T> implements List<T> {
    private static final int DEFAULT_CAPACITY = 10;
    private static final int GROWTH_DIVISOR = 2;
    private T[] elements;
    private int size;

    @SuppressWarnings("unchecked")
    public ArrayList() {
        elements = (T[]) new Object[DEFAULT_CAPACITY];
        size = 0;
    }

    @Override
    public void add(T value) {
        growIfNeeded();

        elements[size] = value;
        size++;
    }

    @Override
    public void add(T value, int index) {
        if (index < 0 || index > size) {
            throw new ArrayListIndexOutOfBoundsException("Invalid index: " + index);
        }

        growIfNeeded();

        System.arraycopy(elements, index,
                elements, index + 1, size - index);

        elements[index] = value;
        size++;
    }

    @Override
    public void addAll(List<T> list) {
        int listSize = list.size();

        for (int i = 0; i < listSize; i++) {
            add(list.get(i));
        }
    }

    @Override
    public T get(int index) {
        checkIndex(index);
        return elements[index];
    }

    @Override
    public void set(T value, int index) {
        checkIndex(index);
        elements[index] = value;
    }

    @Override
    public T remove(int index) {
        checkIndex(index);

        final T removedElement = elements[index];
        System.arraycopy(elements, index + 1,
                elements, index, size - index - 1);
        size--;
        elements[size] = null;
        return removedElement;
    }

    @Override
    public T remove(T element) {
        for (int elementIndex = 0; elementIndex < size; elementIndex++) {
            if (elements[elementIndex] == null
                    ? element == null
                    : elements[elementIndex].equals(element)) {
                return remove(elementIndex);
            }
        }

        throw new NoSuchElementException("Invalid element: " + element);
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @SuppressWarnings("unchecked")
    private void growIfNeeded() {
        if (size == elements.length) {
            int newCapacity = elements.length + elements.length / GROWTH_DIVISOR;
            T[] newElements = (T[]) new Object[newCapacity];

            for (int elementIndex = 0; elementIndex < size; elementIndex++) {
                newElements[elementIndex] = elements[elementIndex];
            }

            elements = newElements;
        }
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new ArrayListIndexOutOfBoundsException("Invalid index: " + index);
        }
    }
}
