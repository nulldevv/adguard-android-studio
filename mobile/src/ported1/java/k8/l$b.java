package k8;

/** LazyField.java */
public class l$b implements java.util.Map.Entry {
    public java.util.Map.Entry e;

    public l$b(java.util.Map.Entry entry) {
        this.e = entry;
    }

    public l$b(java.util.Map.Entry entry, k8.l$a item) {
        this(entry);
    }

    public Object getKey() {
        java.util.Map.Entry entry = this.e;
        return entry.getKey();
    }

    public Object getValue() {
        java.util.Map.Entry entry = this.e;
        Object object = entry.getValue();
        k8.l item = (k8.l) object;
        if (item != null) {
            k8.q item2 = item.e();
            return item2;
        }
        return null;
    }

    public Object setValue(Object object) {
        boolean flag = object instanceof k8.q;
        if (!flag) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
            throw illegalArgumentException;
        }
        java.util.Map.Entry entry = this.e;
        Object object2 = entry.getValue();
        k8.l item = (k8.l) object2;
        k8.q item2 = (k8.q) object;
        k8.q item3 = ((k8.m) item).d(item2);
        return item3;
    }
}
