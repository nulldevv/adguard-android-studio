package k8;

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
        boolean flag = object2 instanceof k8.l;
        if (!flag) {
            return entry;
        }
        k8.l$b item = new k8.l$b(entry, (k8.l$a) null);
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
