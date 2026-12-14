package n6;

/** ReversedViews.kt */
public final class S$a implements java.util.ListIterator, C6.a {
    public final java.util.ListIterator e;
    public final n6.S i;

    public S$a(n6.S item, int value) {
        this.i = item;
        java.util.List list = n6.S.c(item);
        int value2 = n6.y.R((java.util.List) item, value);
        java.util.ListIterator listIterator = list.listIterator(value2);
        this.e = listIterator;
    }

    public void add(Object object) {
        java.util.ListIterator listIterator = this.e;
        listIterator.add(object);
        java.util.ListIterator listIterator2 = this.e;
        listIterator2.previous();
    }

    public boolean hasNext() {
        java.util.ListIterator listIterator = this.e;
        return listIterator.hasPrevious();
    }

    public boolean hasPrevious() {
        java.util.ListIterator listIterator = this.e;
        return listIterator.hasNext();
    }

    public Object next() {
        java.util.ListIterator listIterator = this.e;
        return listIterator.previous();
    }

    public int nextIndex() {
        n6.S item = this.i;
        java.util.ListIterator listIterator = this.e;
        int value = listIterator.previousIndex();
        return n6.y.Q((java.util.List) item, value);
    }

    public Object previous() {
        java.util.ListIterator listIterator = this.e;
        return listIterator.next();
    }

    public int previousIndex() {
        n6.S item = this.i;
        java.util.ListIterator listIterator = this.e;
        int value = listIterator.nextIndex();
        return n6.y.Q((java.util.List) item, value);
    }

    public void remove() {
        java.util.ListIterator listIterator = this.e;
        listIterator.remove();
    }

    public void set(Object object) {
        java.util.ListIterator listIterator = this.e;
        listIterator.set(object);
    }
}
