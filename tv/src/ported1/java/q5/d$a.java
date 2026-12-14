package q5;

/** HighLevelEncoder.java */
public class d$a implements java.util.Comparator {
    public final q5.d e;

    public d$a(q5.d item) {
        this.e = item;
    }

    public int a(q5.f item, q5.f item2) {
        int value = item.f();
        int value2 = item2.f();
        return (value - value2);
    }

    public int compare(Object object, Object object2) {
        q5.f item = (q5.f) object;
        q5.f item2 = (q5.f) object2;
        return this.a(item, item2);
    }
}
