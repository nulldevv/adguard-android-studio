package k8;

/** SmallSortedMap.java */
public class v$d implements java.util.Iterator {
    public int e;
    public boolean i;
    public java.util.Iterator j;
    public final k8.v k;

    public v$d(k8.v item) {
        this.k = item;
        this.e = -1;
    }

    public v$d(k8.v item, k8.v$a item2) {
        this(item);
    }

    public final java.util.Iterator a() {
        java.util.Iterator iterator = this.j;
        if (iterator != null) {
            return this.j;
        }
        k8.v item = this.k;
        java.util.Map map = k8.v.d(item);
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
        k8.v item = this.k;
        java.util.List list = k8.v.b(item);
        int value3 = list.size();
        if (value2 >= value3) {
            java.util.Iterator iterator = this.a();
            Object object = iterator.next();
            return (java.util.Map.Entry) object;
        }
        k8.v item2 = this.k;
        java.util.List list2 = k8.v.b(item2);
        int value4 = this.e;
        Object object2 = list2.get(value4);
        return (java.util.Map.Entry) object2;
    }

    public boolean hasNext() {
        int value = this.e;
        int value2 = (value + 1);
        k8.v item = this.k;
        java.util.List list = k8.v.b(item);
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
        k8.v item = this.k;
        k8.v.a(item);
        int value = this.e;
        k8.v item2 = this.k;
        java.util.List list = k8.v.b(item2);
        int value2 = list.size();
        if (value >= value2) {
            java.util.Iterator iterator = this.a();
            iterator.remove();
            return;
        }
        k8.v item3 = this.k;
        int value3 = this.e;
        int value4 = (value3 + -1);
        this.e = value4;
        k8.v.c(item3, value3);
    }
}
