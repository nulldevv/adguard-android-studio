package E7;

/** MemberDeserializer.kt */
public final class x$b extends kotlin.jvm.internal.r implements B6.a {
    public final E7.x e;
    public final boolean i;
    public final l7.n j;

    public x$b(E7.x item, boolean flag, l7.n item2) {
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
        boolean flag = this.i;
        E7.x item5 = this.e;
        l7.n item6 = this.j;
        if (!flag) {
            E7.m item7 = E7.x.b(item5);
            E7.k item8 = item7.c();
            E7.c item9 = item8.d();
            java.util.List list = ((E7.f) item9).a(item4, item6);
            java.util.List list2 = n6.q.Z0((Iterable) list);
            if (list2 != null) {
                return list2;
            }
            return n6.q.m();
        }
        E7.m item10 = E7.x.b(item5);
        E7.k item11 = item10.c();
        E7.c item12 = item11.d();
        java.util.List list3 = ((E7.f) item12).k(item4, item6);
        java.util.List list4 = n6.q.Z0((Iterable) list3);
        if (list4 != null) {
            return list4;
        }
        return n6.q.m();
    }
}
