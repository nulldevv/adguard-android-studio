package f7;

/** RawSubstitution.kt */
public final class g$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final R6.e e;
    public final f7.g i;
    public final I7.O j;
    public final f7.a k;

    public g$b(R6.e item, f7.g item2, I7.O item3, f7.a item4) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
    }

    public final I7.O a(J7.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.f((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        R6.e item = this.e;
        boolean flag = item instanceof R6.e;
        if (!flag) {
            if (0 == 0) {
                return null;
            }
            q7.b item2 = y7.c.k((R6.h) null);
            if (item2 != null) {
                R6.e item3 = kotlinTypeRefiner.b(item2);
                if (item3 != null) {
                    R6.e item4 = this.e;
                    boolean flag2 = kotlin.jvm.internal.p.a((Object) item3, (Object) item4);
                    if (!flag2) {
                        f7.g item5 = this.i;
                        I7.O item6 = this.j;
                        f7.a item7 = this.k;
                        m6.n item8 = f7.g.i(item5, item6, item3, item7);
                        Object object = item8.c();
                        return (I7.O) object;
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
        q7.b item9 = y7.c.k((R6.h) item);
        if (item9 != null) {
            R6.e item10 = kotlinTypeRefiner.b(item9);
            if (item10 != null) {
                R6.e item11 = this.e;
                boolean flag3 = kotlin.jvm.internal.p.a((Object) item10, (Object) item11);
                if (!flag3) {
                    f7.g item12 = this.i;
                    I7.O item13 = this.j;
                    f7.a item14 = this.k;
                    m6.n item15 = f7.g.i(item12, item13, item10, item14);
                    Object object2 = item15.c();
                    return (I7.O) object2;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public Object invoke(Object object) {
        J7.g item = (J7.g) object;
        I7.O item2 = this.a(item);
        return item2;
    }
}
