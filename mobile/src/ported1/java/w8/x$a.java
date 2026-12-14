package w8;

/** MemberDeserializer.kt */
public final class x$a extends kotlin.jvm.internal.r implements t7.a {
    public final w8.x e;
    public final k8.q i;
    public final w8.b j;

    public x$a(w8.x item, k8.q item2, w8.b item3) {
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
        w8.x item = this.e;
        w8.m item2 = w8.x.b(item);
        J7.m item3 = item2.e();
        w8.A item4 = w8.x.a(item, item3);
        if (item4 == null) {
            if (0 != 0) {
                return null;
            }
            return f7.q.m();
        }
        w8.x item5 = this.e;
        k8.q item6 = this.i;
        w8.b item7 = this.j;
        w8.m item8 = w8.x.b(item5);
        w8.k item9 = item8.c();
        w8.c item10 = item9.d();
        java.util.List list = ((w8.f) item10).f(item4, item6, item7);
        java.util.List list2 = f7.q.Z0((Iterable) list);
        if (list2 != null) {
            return list2;
        }
        return f7.q.m();
    }
}
