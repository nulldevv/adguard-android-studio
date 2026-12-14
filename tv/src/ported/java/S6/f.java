package S6;

/** annotationUtil.kt */
public final class f {
    public static final q7.f a;
    public static final q7.f b;
    public static final q7.f c;
    public static final q7.f d;
    public static final q7.f e;

    private f() {}

    static {
        q7.f item = q7.f.j("message");
        kotlin.jvm.internal.p.e((Object) item, "identifier(...)");
        a = item;
        q7.f item2 = q7.f.j("replaceWith");
        kotlin.jvm.internal.p.e((Object) item2, "identifier(...)");
        b = item2;
        q7.f item3 = q7.f.j("level");
        kotlin.jvm.internal.p.e((Object) item3, "identifier(...)");
        c = item3;
        q7.f item4 = q7.f.j("expression");
        kotlin.jvm.internal.p.e((Object) item4, "identifier(...)");
        d = item4;
        q7.f item5 = q7.f.j("imports");
        kotlin.jvm.internal.p.e((Object) item5, "identifier(...)");
        e = item5;
    }

    public static final S6.c a(O6.h item, String message, String replaceWith, String level, boolean flag) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) message, "message");
        kotlin.jvm.internal.p.f((Object) replaceWith, "replaceWith");
        kotlin.jvm.internal.p.f((Object) level, "level");
        q7.c item2 = O6.k$a.B;
        q7.f item3 = S6.f.d;
        w7.v item4 = new w7.v(replaceWith);
        m6.n item5 = m6.t.a((Object) item3, (Object) item4);
        q7.f item6 = S6.f.e;
        java.util.List list = n6.q.m();
        S6.f$a item7 = new S6.f$a(item);
        w7.b item8 = new w7.b(list, (kotlin.jvm.functions.Function1) item7);
        m6.n item9 = m6.t.a((Object) item6, (Object) item8);
        m6.n[] array = new m6.n[] {item5, item9};
        java.util.Map map = n6.L.k(array);
        S6.j item10 = new S6.j(item, item2, map, false, 8, (kotlin.jvm.internal.h) null);
        q7.c item11 = O6.k$a.y;
        q7.f item12 = S6.f.a;
        w7.v item13 = new w7.v(message);
        m6.n item14 = m6.t.a((Object) item12, (Object) item13);
        q7.f item15 = S6.f.b;
        w7.a item16 = new w7.a((S6.c) item10);
        m6.n item17 = m6.t.a((Object) item15, (Object) item16);
        q7.f item18 = S6.f.c;
        q7.c item19 = O6.k$a.A;
        q7.b item20 = q7.b.m(item19);
        kotlin.jvm.internal.p.e((Object) item20, "topLevel(...)");
        q7.f item21 = q7.f.j(level);
        kotlin.jvm.internal.p.e((Object) item21, "identifier(...)");
        w7.j item22 = new w7.j(item20, item21);
        m6.n item23 = m6.t.a((Object) item18, (Object) item22);
        m6.n[] array2 = new m6.n[] {item14, item17, item23};
        java.util.Map map2 = n6.L.k(array2);
        S6.j item24 = new S6.j(item, item11, map2, flag);
        return item24;
    }

    public static S6.c b(O6.h item, String text, String text2, String text3, boolean flag, int value, Object object) {
        int value2 = (value & 2);
        if (value2 == 0) {
            int value3 = (value & 4);
            if (value3 == 0) {
                int value4 = (value & 8);
                if (value4 == 0) {
                    return S6.f.a(item, text, text2, text3, flag);
                }
                return S6.f.a(item, text, text2, text3, false);
            }
            int value5 = (value & 8);
            if (value5 == 0) {
                return S6.f.a(item, text, text2, "WARNING", flag);
            }
            return S6.f.a(item, text, text2, "WARNING", false);
        }
        int value6 = (value & 4);
        if (value6 == 0) {
            int value7 = (value & 8);
            if (value7 == 0) {
                return S6.f.a(item, text, "", text3, flag);
            }
            return S6.f.a(item, text, "", text3, false);
        }
        int value8 = (value & 8);
        if (value8 == 0) {
            return S6.f.a(item, text, "", "WARNING", flag);
        }
        return S6.f.a(item, text, "", "WARNING", false);
    }
}
