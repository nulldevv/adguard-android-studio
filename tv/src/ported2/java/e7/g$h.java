package e7;

/** LazyJavaClassMemberScope.kt */
public final class g$h extends kotlin.jvm.internal.r implements B6.a {
    public final d7.g e;
    public final e7.g i;

    public g$h(d7.g item, e7.g item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final java.util.Set a() {
        d7.g item = this.e;
        e7.g item2 = this.i;
        d7.b item3 = item.a();
        z7.f item4 = item3.w();
        R6.e item5 = item2.z0();
        java.util.List list = item4.h(item, item5);
        return n6.q.d1((Iterable) list);
    }

    public Object invoke() {
        java.util.Set set = this.a();
        return set;
    }
}
