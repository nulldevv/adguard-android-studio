package E7;

/** MemberDeserializer.kt */
public final class x$a extends kotlin.jvm.internal.r implements B6.a {
    public final E7.x e;
    public final s7.q i;
    public final E7.b j;

    public x$a(E7.x item, s7.q item2, E7.b item3) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        E7.x item = this.e;
        E7.m item2 = E7.x.b(item);
        R6.m item3 = item2.e();
        E7.A item4 = E7.x.a(item, item3);
        if (item4 == null) {
            if (0 != 0) {
                return null;
            }
            return n6.q.m();
        }
        E7.x item5 = this.e;
        s7.q item6 = this.i;
        E7.b item7 = this.j;
        E7.m item8 = E7.x.b(item5);
        E7.k item9 = item8.c();
        E7.c item10 = item9.d();
        java.util.List list = ((E7.f) item10).f(item4, item6, item7);
        java.util.List list2 = n6.q.Z0((Iterable) list);
        if (list2 != null) {
            return list2;
        }
        return n6.q.m();
    }
}
