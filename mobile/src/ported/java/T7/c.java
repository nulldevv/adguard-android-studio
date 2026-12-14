package T7;

/** JavaAnnotationMapper.kt */
public final class c {
    public static final T7.c a;
    public static final i8.f b;
    public static final i8.f c;
    public static final i8.f d;
    public static final java.util.Map e;

    static {
        T7.c item = new T7.c();
        a = item;
        i8.f item2 = i8.f.j("message");
        kotlin.jvm.internal.p.f((Object) item2, "identifier(...)");
        b = item2;
        i8.f item3 = i8.f.j("allowedTargets");
        kotlin.jvm.internal.p.f((Object) item3, "identifier(...)");
        c = item3;
        i8.f item4 = i8.f.j("value");
        kotlin.jvm.internal.p.f((Object) item4, "identifier(...)");
        d = item4;
        i8.c item5 = G7.k$a.H;
        i8.c item6 = S7.B.d;
        e7.n item7 = e7.t.a((Object) item5, (Object) item6);
        i8.c item8 = G7.k$a.L;
        i8.c item9 = S7.B.f;
        e7.n item10 = e7.t.a((Object) item8, (Object) item9);
        i8.c item11 = G7.k$a.P;
        i8.c item12 = S7.B.i;
        e7.n item13 = e7.t.a((Object) item11, (Object) item12);
        e7.n[] array = new e7.n[] {item7, item10, item13};
        java.util.Map map = f7.L.k(array);
        e = map;
    }

    public c() {}

    public static K7.c f(T7.c item, Z7.a item2, V7.g item3, boolean flag, int value, Object object) {
        int value2 = (value & 4);
        if (value2 == 0) {
            return item.e(item2, item3, flag);
        }
        return item.e(item2, item3, false);
    }

    public final K7.c a(i8.c kotlinName, Z7.d annotationOwner, V7.g c) {
        kotlin.jvm.internal.p.g((Object) kotlinName, "kotlinName");
        kotlin.jvm.internal.p.g((Object) annotationOwner, "annotationOwner");
        kotlin.jvm.internal.p.g((Object) c, "c");
        i8.c item = G7.k$a.y;
        boolean flag = kotlin.jvm.internal.p.b((Object) kotlinName, (Object) item);
        if (!flag) {
            java.util.Map map = T7.c.e;
            Object object = map.get((Object) kotlinName);
            i8.c item2 = (i8.c) object;
            if (item2 == null) {
                return null;
            }
            Z7.a item3 = annotationOwner.f(item2);
            if (item3 == null) {
                return null;
            }
            T7.c item4 = T7.c.a;
            return T7.c.f(item4, item3, c, false, 4, (Object) null);
        }
        i8.c item5 = S7.B.h;
        kotlin.jvm.internal.p.f((Object) item5, "DEPRECATED_ANNOTATION");
        Z7.a item6 = annotationOwner.f(item5);
        if (item6 != null) {
            T7.e item7 = new T7.e(item6, c);
            return item7;
        }
        boolean flag2 = annotationOwner.o();
        if (!flag2) {
            java.util.Map map2 = T7.c.e;
            Object object2 = map2.get((Object) kotlinName);
            i8.c item8 = (i8.c) object2;
            if (item8 == null) {
                return null;
            }
            Z7.a item9 = annotationOwner.f(item8);
            if (item9 == null) {
                return null;
            }
            T7.c item10 = T7.c.a;
            return T7.c.f(item10, item9, c, false, 4, (Object) null);
        }
        T7.e item11 = new T7.e(item6, c);
        return item11;
    }

    public final i8.f b() {
        return T7.c.b;
    }

    public final i8.f c() {
        return T7.c.d;
    }

    public final i8.f d() {
        return T7.c.c;
    }

    public final K7.c e(Z7.a annotation, V7.g c, boolean flag) {
        kotlin.jvm.internal.p.g((Object) annotation, "annotation");
        kotlin.jvm.internal.p.g((Object) c, "c");
        i8.b item = annotation.j();
        i8.c item2 = S7.B.d;
        i8.b item3 = i8.b.m(item2);
        boolean flag2 = kotlin.jvm.internal.p.b((Object) item, (Object) item3);
        if (!flag2) {
            i8.c item4 = S7.B.f;
            i8.b item5 = i8.b.m(item4);
            boolean flag3 = kotlin.jvm.internal.p.b((Object) item, (Object) item5);
            if (!flag3) {
                i8.c item6 = S7.B.i;
                i8.b item7 = i8.b.m(item6);
                boolean flag4 = kotlin.jvm.internal.p.b((Object) item, (Object) item7);
                if (!flag4) {
                    i8.c item8 = S7.B.h;
                    i8.b item9 = i8.b.m(item8);
                    boolean flag5 = kotlin.jvm.internal.p.b((Object) item, (Object) item9);
                    if (!flag5) {
                        W7.e item10 = new W7.e(c, annotation, flag);
                        return item10;
                    }
                    return null;
                }
                i8.c item11 = G7.k$a.P;
                T7.b item12 = new T7.b(c, annotation, item11);
                return item12;
            }
            T7.h item13 = new T7.h(annotation, c);
            return item13;
        }
        T7.i item14 = new T7.i(annotation, c);
        return item14;
    }
}
