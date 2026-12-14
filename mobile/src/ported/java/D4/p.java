package D4;

/** Recycler.kt */
public final class p {
    public final int a;
    public final java.util.List b;
    public final kotlin.jvm.functions.Function2 c;
    public final kotlin.jvm.functions.Function2 d;
    public Object e;

    public p(int value, java.util.List list, kotlin.jvm.functions.Function2 binder, kotlin.jvm.functions.Function2 selector, Object object) {
        kotlin.jvm.internal.p.g((Object) list, "list");
        kotlin.jvm.internal.p.g((Object) binder, "binder");
        kotlin.jvm.internal.p.g((Object) selector, "selector");
        this.a = value;
        this.b = list;
        this.c = binder;
        this.d = selector;
        this.e = object;
    }

    public final kotlin.jvm.functions.Function2 a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    public final java.util.List c() {
        return this.b;
    }

    public final Object d() {
        return this.e;
    }

    public final kotlin.jvm.functions.Function2 e() {
        return this.d;
    }

    public final void f(Object object) {
        this.e = object;
    }
}
