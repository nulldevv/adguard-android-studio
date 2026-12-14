package s7;

/** SmallSortedMap.java */
public class v$d implements java.util.Iterator {
    public int e;
    public boolean i;
    public java.util.Iterator j;
    public final s7.v k;

    public v$d(s7.v item) {
        this.k = item;
        this.e = -1;
    }

    public v$d(s7.v item, s7.v$a item2) {
        this(item);
    }

    public final java.util.Iterator a() {
        java.util.Iterator iterator = this.j;
        if (iterator != null) {
            return this.j;
        }
        s7.v item = this.k;
        java.util.Map map = s7.v.d(item);
        java.util.Set set = map.entrySet();
        java.util.Iterator iterator2 = set.iterator();
        this.j = iterator2;
        return this.j;
    }

    public java.util.Map.Entry b() {
        this.i = true;
        int value = this.e;
        int value2 = (value + 1);
        this.e = value2;
        s7.v item = this.k;
        java.util.List list = s7.v.b(item);
        int value3 = list.size();
        if (value2 >= value3) {
            java.util.Iterator iterator = this.a();
            Object object = iterator.next();
            return (java.util.Map.Entry) object;
        }
        s7.v item2 = this.k;
        java.util.List list2 = s7.v.b(item2);
        int value4 = this.e;
        Object object2 = list2.get(value4);
        return (java.util.Map.Entry) object2;
    }

    public boolean hasNext() {
        int value = this.e;
        int value2 = (value + 1);
        s7.v item = this.k;
        java.util.List list = s7.v.b(item);
        int value3 = list.size();
        if (value2 < value3) {
            return true;
        }
        java.util.Iterator iterator = this.a();
        boolean flag = iterator.hasNext();
        if (!flag) {
            return false;
        }
        return true;
    }

    public Object next() {
        java.util.Map.Entry entry = this.b();
        return entry;
    }

    public void remove() {
        boolean flag = this.i;
        if (!flag) {
            IllegalStateException illegalStateException = new IllegalStateException("remove() was called before next()");
            throw illegalStateException;
        }
        this.i = false;
        s7.v item = this.k;
        s7.v.a(item);
        int value = this.e;
        s7.v item2 = this.k;
        java.util.List list = s7.v.b(item2);
        int value2 = list.size();
        if (value >= value2) {
            java.util.Iterator iterator = this.a();
            iterator.remove();
            return;
        }
        s7.v item3 = this.k;
        int value3 = this.e;
        int value4 = (value3 + -1);
        this.e = value4;
        s7.v.c(item3, value3);
    }
}
