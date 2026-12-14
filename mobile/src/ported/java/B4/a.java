package B4;

/** ActInflater.kt */
public abstract class a {
    public static final B4.a$a b;
    public static final C3.a c;
    public final int a;

    static {
        B4.a$a item = new B4.a$a((kotlin.jvm.internal.h) null);
        b = item;
        C3.q item2 = C3.q.a;
        Class type = B4.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        C3.a item4 = new C3.a(item3);
        c = item4;
    }

    public a(int value) {
        this.a = value;
    }

    public static final C3.a a() {
        return B4.a.c;
    }

    public static final C3.a c() {
        B4.a$a item = B4.a.b;
        return item.a();
    }

    public final int b() {
        return this.a;
    }

    public abstract int d();

    public abstract void e(android.view.ViewGroup viewGroup, y4.p item, int value);
}
