package f7;

/** ReversedViews.kt */
public final class S$a implements java.util.ListIterator, u7.a {
    public final java.util.ListIterator e;
    public final f7.S i;

    public S$a(f7.S item, int value) {
        this.i = item;
        java.util.List list = f7.S.c(item);
        int value2 = f7.y.R((java.util.List) item, value);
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
        f7.S item = this.i;
        java.util.ListIterator listIterator = this.e;
        int value = listIterator.previousIndex();
        return f7.y.Q((java.util.List) item, value);
    }

    public Object previous() {
        java.util.ListIterator listIterator = this.e;
        return listIterator.next();
    }

    public int previousIndex() {
        f7.S item = this.i;
        java.util.ListIterator listIterator = this.e;
        int value = listIterator.nextIndex();
        return f7.y.Q((java.util.List) item, value);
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
