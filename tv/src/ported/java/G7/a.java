package G7;

/** DeserializedAnnotations.kt */
public class a implements S6.g {
    public static final I6.k[] i;
    public final H7.i e;

    static {
        Class type = G7.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        kotlin.jvm.internal.B item = new kotlin.jvm.internal.B((I6.e) kClass, "annotations", "getAnnotations()Ljava/util/List;");
        I6.m item2 = kotlin.jvm.internal.G.h((kotlin.jvm.internal.A) item);
        I6.k[] array = new I6.k[1];
        array[0] = item2;
        i = array;
    }

    public a(H7.n storageManager, B6.a compute) {
        kotlin.jvm.internal.p.f((Object) storageManager, "storageManager");
        kotlin.jvm.internal.p.f((Object) compute, "compute");
        H7.i item = storageManager.a(compute);
        this.e = item;
    }

    private final java.util.List a() {
        H7.i item = this.e;
        I6.k[] array = G7.a.i;
        I6.k item2 = array[0];
        Object object = H7.m.a(item, (Object) this, item2);
        return (java.util.List) object;
    }

    public boolean T(q7.c item) {
        return S6.g$b.b((S6.g) this, item);
    }

    public S6.c f(q7.c item) {
        return S6.g$b.a((S6.g) this, item);
    }

    public boolean isEmpty() {
        java.util.List list = this.a();
        return list.isEmpty();
    }

    public java.util.Iterator iterator() {
        java.util.List list = this.a();
        return list.iterator();
    }
}
