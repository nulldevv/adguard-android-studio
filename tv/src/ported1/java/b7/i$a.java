package b7;

/** JavaAnnotationMapper.kt */
public final class i$a extends kotlin.jvm.internal.r implements B6.a {
    public final b7.i e;

    public i$a(b7.i item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.Map map = this.invokeTyped();
        return map;
    }

    public final java.util.Map invokeTyped() {
        b7.i item = this.e;
        h7.b item2 = ((b7.b) item).b();
        boolean flag = item2 instanceof h7.e;
        if (!flag) {
            boolean flag2 = item2 instanceof h7.m;
            if (!flag2) {
                if (0 == 0) {
                    if (0 != 0) {
                        return null;
                    }
                    return n6.L.h();
                }
                b7.c item3 = b7.c.a;
                q7.f item4 = item3.d();
                m6.n item5 = m6.t.a((Object) item4, (Object) null);
                java.util.Map map = n6.L.e(item5);
                if (map != null) {
                    return map;
                }
                return n6.L.h();
            }
            b7.d item6 = b7.d.a;
            b7.i item7 = this.e;
            h7.b item8 = ((b7.b) item7).b();
            java.util.List list = n6.q.e((Object) item8);
            w7.g item9 = item6.c(list);
            if (item9 == null) {
                if (0 != 0) {
                    return null;
                }
                return n6.L.h();
            }
            b7.c item10 = b7.c.a;
            q7.f item11 = item10.d();
            m6.n item12 = m6.t.a((Object) item11, (Object) item9);
            java.util.Map map2 = n6.L.e(item12);
            if (map2 != null) {
                return map2;
            }
            return n6.L.h();
        }
        b7.d item13 = b7.d.a;
        b7.i item14 = this.e;
        h7.b item15 = ((b7.b) item14).b();
        h7.e item16 = (h7.e) item15;
        java.util.List list2 = item16.e();
        w7.g item17 = item13.c(list2);
        if (item17 == null) {
            if (0 != 0) {
                return null;
            }
            return n6.L.h();
        }
        b7.c item18 = b7.c.a;
        q7.f item19 = item18.d();
        m6.n item20 = m6.t.a((Object) item19, (Object) item17);
        java.util.Map map3 = n6.L.e(item20);
        if (map3 != null) {
            return map3;
        }
        return n6.L.h();
    }
}
