package b7;

/** JavaAnnotationMapper.kt */
public final class c {
    public static final b7.c a;
    public static final q7.f b;
    public static final q7.f c;
    public static final q7.f d;
    public static final java.util.Map e;

    static {
        b7.c item = new b7.c();
        a = item;
        q7.f item2 = q7.f.j("message");
        kotlin.jvm.internal.p.e((Object) item2, "identifier(...)");
        b = item2;
        q7.f item3 = q7.f.j("allowedTargets");
        kotlin.jvm.internal.p.e((Object) item3, "identifier(...)");
        c = item3;
        q7.f item4 = q7.f.j("value");
        kotlin.jvm.internal.p.e((Object) item4, "identifier(...)");
        d = item4;
        q7.c item5 = O6.k$a.H;
        q7.c item6 = a7.B.d;
        m6.n item7 = m6.t.a((Object) item5, (Object) item6);
        q7.c item8 = O6.k$a.L;
        q7.c item9 = a7.B.f;
        m6.n item10 = m6.t.a((Object) item8, (Object) item9);
        q7.c item11 = O6.k$a.P;
        q7.c item12 = a7.B.i;
        m6.n item13 = m6.t.a((Object) item11, (Object) item12);
        m6.n[] array = new m6.n[] {item7, item10, item13};
        java.util.Map map = n6.L.k(array);
        e = map;
    }

    public c() {}

    public static S6.c f(b7.c item, h7.a item2, d7.g item3, boolean flag, int value, Object object) {
        int value2 = (value & 4);
        if (value2 == 0) {
            return item.e(item2, item3, flag);
        }
        return item.e(item2, item3, false);
    }

    public final S6.c a(q7.c kotlinName, h7.d annotationOwner, d7.g c) {
        kotlin.jvm.internal.p.f((Object) kotlinName, "kotlinName");
        kotlin.jvm.internal.p.f((Object) annotationOwner, "annotationOwner");
        kotlin.jvm.internal.p.f((Object) c, "c");
        q7.c item = O6.k$a.y;
        boolean flag = kotlin.jvm.internal.p.a((Object) kotlinName, (Object) item);
        if (!flag) {
            java.util.Map map = b7.c.e;
            Object object = map.get((Object) kotlinName);
            q7.c item2 = (q7.c) object;
            if (item2 == null) {
                return null;
            }
            h7.a item3 = annotationOwner.f(item2);
            if (item3 == null) {
                return null;
            }
            b7.c item4 = b7.c.a;
            return b7.c.f(item4, item3, c, false, 4, (Object) null);
        }
        q7.c item5 = a7.B.h;
        kotlin.jvm.internal.p.e((Object) item5, "DEPRECATED_ANNOTATION");
        h7.a item6 = annotationOwner.f(item5);
        if (item6 != null) {
            b7.e item7 = new b7.e(item6, c);
            return item7;
        }
        boolean flag2 = annotationOwner.p();
        if (!flag2) {
            java.util.Map map2 = b7.c.e;
            Object object2 = map2.get((Object) kotlinName);
            q7.c item8 = (q7.c) object2;
            if (item8 == null) {
                return null;
            }
            h7.a item9 = annotationOwner.f(item8);
            if (item9 == null) {
                return null;
            }
            b7.c item10 = b7.c.a;
            return b7.c.f(item10, item9, c, false, 4, (Object) null);
        }
        b7.e item11 = new b7.e(item6, c);
        return item11;
    }

    public final q7.f b() {
        return b7.c.b;
    }

    public final q7.f c() {
        return b7.c.d;
    }

    public final q7.f d() {
        return b7.c.c;
    }

    public final S6.c e(h7.a annotation, d7.g c, boolean flag) {
        kotlin.jvm.internal.p.f((Object) annotation, "annotation");
        kotlin.jvm.internal.p.f((Object) c, "c");
        q7.b item = annotation.j();
        q7.c item2 = a7.B.d;
        q7.b item3 = q7.b.m(item2);
        boolean flag2 = kotlin.jvm.internal.p.a((Object) item, (Object) item3);
        if (!flag2) {
            q7.c item4 = a7.B.f;
            q7.b item5 = q7.b.m(item4);
            boolean flag3 = kotlin.jvm.internal.p.a((Object) item, (Object) item5);
            if (!flag3) {
                q7.c item6 = a7.B.i;
                q7.b item7 = q7.b.m(item6);
                boolean flag4 = kotlin.jvm.internal.p.a((Object) item, (Object) item7);
                if (!flag4) {
                    q7.c item8 = a7.B.h;
                    q7.b item9 = q7.b.m(item8);
                    boolean flag5 = kotlin.jvm.internal.p.a((Object) item, (Object) item9);
                    if (!flag5) {
                        e7.e item10 = new e7.e(c, annotation, flag);
                        return item10;
                    }
                    return null;
                }
                q7.c item11 = O6.k$a.P;
                b7.b item12 = new b7.b(c, annotation, item11);
                return item12;
            }
            b7.h item13 = new b7.h(annotation, c);
            return item13;
        }
        b7.i item14 = new b7.i(annotation, c);
        return item14;
    }
}
