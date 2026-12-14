package s7;

/** LazyField.java */
public class l$c implements java.util.Iterator {
    public java.util.Iterator e;

    public l$c(java.util.Iterator iterator) {
        this.e = iterator;
    }

    public java.util.Map.Entry a() {
        java.util.Iterator iterator = this.e;
        Object object = iterator.next();
        java.util.Map.Entry entry = (java.util.Map.Entry) object;
        Object object2 = entry.getValue();
        boolean flag = object2 instanceof s7.l;
        if (!flag) {
            return entry;
        }
        s7.l$b item = new s7.l$b(entry, (s7.l$a) null);
        return item;
    }

    public boolean hasNext() {
        java.util.Iterator iterator = this.e;
        return iterator.hasNext();
    }

    public Object next() {
        java.util.Map.Entry entry = this.a();
        return entry;
    }

    public void remove() {
        java.util.Iterator iterator = this.e;
        iterator.remove();
    }
}
