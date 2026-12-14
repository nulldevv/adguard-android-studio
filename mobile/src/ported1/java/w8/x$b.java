package w8;

/** MemberDeserializer.kt */
public final class x$b extends kotlin.jvm.internal.r implements t7.a {
    public final w8.x e;
    public final boolean i;
    public final d8.n j;

    public x$b(w8.x item, boolean flag, d8.n item2) {
        super(0);
        this.e = item;
        this.i = flag;
        this.j = item2;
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
        boolean flag = this.i;
        w8.x item5 = this.e;
        d8.n item6 = this.j;
        if (!flag) {
            w8.m item7 = w8.x.b(item5);
            w8.k item8 = item7.c();
            w8.c item9 = item8.d();
            java.util.List list = ((w8.f) item9).i(item4, item6);
            java.util.List list2 = f7.q.Z0((Iterable) list);
            if (list2 != null) {
                return list2;
            }
            return f7.q.m();
        }
        w8.m item10 = w8.x.b(item5);
        w8.k item11 = item10.c();
        w8.c item12 = item11.d();
        java.util.List list3 = ((w8.f) item12).h(item4, item6);
        java.util.List list4 = f7.q.Z0((Iterable) list3);
        if (list4 != null) {
            return list4;
        }
        return f7.q.m();
    }
}
