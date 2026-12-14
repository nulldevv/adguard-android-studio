package C3;

/** ActInflater.kt */
public abstract class a {
    public static final C3.a$a b;
    public static final F2.a c;
    public final int a;

    static {
        C3.a$a item = new C3.a$a((kotlin.jvm.internal.h) null);
        b = item;
        F2.q item2 = F2.q.a;
        Class type = C3.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        F2.a item4 = new F2.a(item3);
        c = item4;
    }

    public a(int value) {
        this.a = value;
    }

    public static final F2.a a() {
        return C3.a.c;
    }

    public static final F2.a c() {
        C3.a$a item = C3.a.b;
        return item.a();
    }

    public final int b() {
        return this.a;
    }

    public abstract int d();

    public abstract void e(android.view.ViewGroup viewGroup, z3.n item, int value);
}
