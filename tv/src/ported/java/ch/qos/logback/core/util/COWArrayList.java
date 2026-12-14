package ch.qos.logback.core.util;

public class COWArrayList implements java.util.List {
    java.util.concurrent.atomic.AtomicBoolean fresh;
    final Object[] modelArray;
    Object[] ourCopy;
    java.util.concurrent.CopyOnWriteArrayList underlyingList;

    public COWArrayList(Object[] array) {
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.fresh = atomicBoolean;
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = new java.util.concurrent.CopyOnWriteArrayList();
        this.underlyingList = copyOnWriteArrayList;
        this.modelArray = array;
    }

    private boolean isFresh() {
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = this.fresh;
        return atomicBoolean.get();
    }

    private void markAsStale() {
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = this.fresh;
        atomicBoolean.set(false);
    }

    private void refreshCopy() {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.underlyingList;
        Object[] array = this.modelArray;
        Object[] array2 = copyOnWriteArrayList.toArray(array);
        this.ourCopy = array2;
        java.util.concurrent.atomic.AtomicBoolean atomicBoolean = this.fresh;
        atomicBoolean.set(true);
    }

    private void refreshCopyIfNecessary() {
        boolean flag = this.isFresh();
        if (flag) {
            return;
        }
        this.refreshCopy();
    }

    public void add(int value, Object object) {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.underlyingList;
        copyOnWriteArrayList.add(value, object);
        this.markAsStale();
    }

    public boolean add(Object object) {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.underlyingList;
        boolean flag = copyOnWriteArrayList.add(object);
        this.markAsStale();
        return flag;
    }

    public boolean addAll(int value, java.util.Collection collection) {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.underlyingList;
        boolean flag = copyOnWriteArrayList.addAll(value, collection);
        this.markAsStale();
        return flag;
    }

    public boolean addAll(java.util.Collection collection) {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.underlyingList;
        boolean flag = copyOnWriteArrayList.addAll(collection);
        this.markAsStale();
        return flag;
    }

    public void addIfAbsent(Object object) {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.underlyingList;
        copyOnWriteArrayList.addIfAbsent(object);
        this.markAsStale();
    }

    public Object[] asTypedArray() {
        this.refreshCopyIfNecessary();
        return this.ourCopy;
    }

    public void clear() {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.underlyingList;
        copyOnWriteArrayList.clear();
        this.markAsStale();
    }

    public boolean contains(Object object) {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.underlyingList;
        return copyOnWriteArrayList.contains(object);
    }

    public boolean containsAll(java.util.Collection collection) {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.underlyingList;
        return copyOnWriteArrayList.containsAll(collection);
    }

    public Object get(int value) {
        this.refreshCopyIfNecessary();
        Object[] array = this.ourCopy;
        return array[value];
    }

    public int indexOf(Object object) {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.underlyingList;
        return copyOnWriteArrayList.indexOf(object);
    }

    public boolean isEmpty() {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.underlyingList;
        return copyOnWriteArrayList.isEmpty();
    }

    public java.util.Iterator iterator() {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.underlyingList;
        return copyOnWriteArrayList.iterator();
    }

    public int lastIndexOf(Object object) {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.underlyingList;
        return copyOnWriteArrayList.lastIndexOf(object);
    }

    public java.util.ListIterator listIterator() {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.underlyingList;
        return copyOnWriteArrayList.listIterator();
    }

    public java.util.ListIterator listIterator(int value) {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.underlyingList;
        return copyOnWriteArrayList.listIterator(value);
    }

    public Object remove(int value) {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.underlyingList;
        Object object = copyOnWriteArrayList.remove(value);
        this.markAsStale();
        return object;
    }

    public boolean remove(Object object) {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.underlyingList;
        boolean flag = copyOnWriteArrayList.remove(object);
        this.markAsStale();
        return flag;
    }

    public boolean removeAll(java.util.Collection collection) {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.underlyingList;
        boolean flag = copyOnWriteArrayList.removeAll(collection);
        this.markAsStale();
        return flag;
    }

    public boolean retainAll(java.util.Collection collection) {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.underlyingList;
        boolean flag = copyOnWriteArrayList.retainAll(collection);
        this.markAsStale();
        return flag;
    }

    public Object set(int value, Object object) {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.underlyingList;
        Object object2 = copyOnWriteArrayList.set(value, object);
        this.markAsStale();
        return object2;
    }

    public int size() {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.underlyingList;
        return copyOnWriteArrayList.size();
    }

    public java.util.List subList(int value, int value2) {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.underlyingList;
        return copyOnWriteArrayList.subList(value, value2);
    }

    public Object[] toArray() {
        this.refreshCopyIfNecessary();
        return this.ourCopy;
    }

    public Object[] toArray(Object[] array) {
        this.refreshCopyIfNecessary();
        return this.ourCopy;
    }
}
