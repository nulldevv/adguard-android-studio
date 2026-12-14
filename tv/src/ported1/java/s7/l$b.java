package s7;

/** LazyField.java */
public class l$b implements java.util.Map.Entry {
    public java.util.Map.Entry e;

    public l$b(java.util.Map.Entry entry) {
        this.e = entry;
    }

    public l$b(java.util.Map.Entry entry, s7.l$a item) {
        this(entry);
    }

    public Object getKey() {
        java.util.Map.Entry entry = this.e;
        return entry.getKey();
    }

    public Object getValue() {
        java.util.Map.Entry entry = this.e;
        Object object = entry.getValue();
        s7.l item = (s7.l) object;
        if (item != null) {
            s7.q item2 = item.e();
            return item2;
        }
        return null;
    }

    public Object setValue(Object object) {
        boolean flag = object instanceof s7.q;
        if (!flag) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
            throw illegalArgumentException;
        }
        java.util.Map.Entry entry = this.e;
        Object object2 = entry.getValue();
        s7.l item = (s7.l) object2;
        s7.q item2 = (s7.q) object;
        s7.q item3 = ((s7.m) item).d(item2);
        return item3;
    }
}
