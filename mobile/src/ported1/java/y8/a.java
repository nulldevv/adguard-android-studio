package y8;

/** DeserializedAnnotations.kt */
public class a implements K7.g {
    public static final A7.k[] i;
    public final z8.i e;

    static {
        Class type = y8.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        kotlin.jvm.internal.B item = new kotlin.jvm.internal.B((A7.e) kClass, "annotations", "getAnnotations()Ljava/util/List;");
        A7.m item2 = kotlin.jvm.internal.H.h((kotlin.jvm.internal.A) item);
        A7.k[] array = new A7.k[1];
        array[0] = item2;
        i = array;
    }

    public a(z8.n storageManager, t7.a compute) {
        kotlin.jvm.internal.p.g((Object) storageManager, "storageManager");
        kotlin.jvm.internal.p.g((Object) compute, "compute");
        z8.i item = storageManager.f(compute);
        this.e = item;
    }

    private final java.util.List a() {
        z8.i item = this.e;
        A7.k[] array = y8.a.i;
        A7.k item2 = array[0];
        Object object = z8.m.a(item, (Object) this, item2);
        return (java.util.List) object;
    }

    public boolean E0(i8.c item) {
        return K7.g$b.b((K7.g) this, item);
    }

    public K7.c f(i8.c item) {
        return K7.g$b.a((K7.g) this, item);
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
