package X7;

/** RawSubstitution.kt */
public final class g$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final J7.e e;
    public final X7.g i;
    public final A8.O j;
    public final X7.a k;

    public g$b(J7.e item, X7.g item2, A8.O item3, X7.a item4) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
    }

    public final A8.O a(B8.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.g((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        J7.e item = this.e;
        boolean flag = item instanceof J7.e;
        if (!flag) {
            if (0 == 0) {
                return null;
            }
            i8.b item2 = q8.c.k((J7.h) null);
            if (item2 != null) {
                J7.e item3 = kotlinTypeRefiner.b(item2);
                if (item3 != null) {
                    J7.e item4 = this.e;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) item3, (Object) item4);
                    if (!flag2) {
                        X7.g item5 = this.i;
                        A8.O item6 = this.j;
                        X7.a item7 = this.k;
                        e7.n item8 = X7.g.i(item5, item6, item3, item7);
                        Object object = item8.c();
                        return (A8.O) object;
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
        if (item == null) {
            return null;
        }
        i8.b item9 = q8.c.k((J7.h) item);
        if (item9 != null) {
            J7.e item10 = kotlinTypeRefiner.b(item9);
            if (item10 != null) {
                J7.e item11 = this.e;
                boolean flag3 = kotlin.jvm.internal.p.b((Object) item10, (Object) item11);
                if (!flag3) {
                    X7.g item12 = this.i;
                    A8.O item13 = this.j;
                    X7.a item14 = this.k;
                    e7.n item15 = X7.g.i(item12, item13, item10, item14);
                    Object object2 = item15.c();
                    return (A8.O) object2;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public Object invoke(Object object) {
        B8.g item = (B8.g) object;
        A8.O item2 = this.a(item);
        return item2;
    }
}
