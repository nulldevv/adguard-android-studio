package M6;

/** ValueClassAwareCaller.kt */
public final class j$a {
    public final H6.h a;
    public final java.util.List[] b;
    public final java.lang.reflect.Method c;

    public j$a(H6.h argumentRange, java.util.List[] unboxParameters, java.lang.reflect.Method method) {
        kotlin.jvm.internal.p.f((Object) argumentRange, "argumentRange");
        kotlin.jvm.internal.p.f((Object) unboxParameters, "unboxParameters");
        this.a = argumentRange;
        this.b = unboxParameters;
        this.c = method;
    }

    public final H6.h a() {
        return this.a;
    }

    public final java.lang.reflect.Method b() {
        return this.c;
    }

    public final java.util.List[] c() {
        return this.b;
    }
}
