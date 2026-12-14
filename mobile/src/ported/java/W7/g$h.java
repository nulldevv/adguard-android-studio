package W7;

/** LazyJavaClassMemberScope.kt */
public final class g$h extends kotlin.jvm.internal.r implements t7.a {
    public final V7.g e;
    public final W7.g i;

    public g$h(V7.g item, W7.g item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final java.util.Set a() {
        V7.g item = this.e;
        W7.g item2 = this.i;
        V7.b item3 = item.a();
        r8.f item4 = item3.w();
        J7.e item5 = item2.z0();
        java.util.List list = item4.f(item, item5);
        return f7.q.d1((Iterable) list);
    }

    public Object invoke() {
        java.util.Set set = this.a();
        return set;
    }
}
