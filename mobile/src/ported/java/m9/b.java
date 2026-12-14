package m9;

/** CombiningEvaluator.java */
public abstract class b extends m9.d {
    public final java.util.ArrayList a;
    public int b;

    public b() {
        super();
        this.b = 0;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.a = arrayList;
    }

    public b(java.util.Collection collection) {
        this();
        java.util.ArrayList arrayList = this.a;
        arrayList.addAll(collection);
        this.d();
    }

    public void b(m9.d item) {
        java.util.ArrayList arrayList = this.a;
        int value = this.b;
        int value2 = (value + -1);
        arrayList.set(value2, (Object) item);
    }

    public m9.d c() {
        int value = this.b;
        if (value <= 0) {
            return null;
        }
        java.util.ArrayList arrayList = this.a;
        int value2 = (value + -1);
        Object object = arrayList.get(value2);
        m9.d item = (m9.d) object;
        return item;
    }

    public void d() {
        java.util.ArrayList arrayList = this.a;
        int value = arrayList.size();
        this.b = value;
    }
}
