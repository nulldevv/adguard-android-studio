package K7;

/** annotationUtil.kt */
public final class f {
    public static final i8.f a;
    public static final i8.f b;
    public static final i8.f c;
    public static final i8.f d;
    public static final i8.f e;

    private f() {}

    static {
        i8.f item = i8.f.j("message");
        kotlin.jvm.internal.p.f((Object) item, "identifier(...)");
        a = item;
        i8.f item2 = i8.f.j("replaceWith");
        kotlin.jvm.internal.p.f((Object) item2, "identifier(...)");
        b = item2;
        i8.f item3 = i8.f.j("level");
        kotlin.jvm.internal.p.f((Object) item3, "identifier(...)");
        c = item3;
        i8.f item4 = i8.f.j("expression");
        kotlin.jvm.internal.p.f((Object) item4, "identifier(...)");
        d = item4;
        i8.f item5 = i8.f.j("imports");
        kotlin.jvm.internal.p.f((Object) item5, "identifier(...)");
        e = item5;
    }

    public static final K7.c a(G7.h item, String message, String replaceWith, String level, boolean flag) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) message, "message");
        kotlin.jvm.internal.p.g((Object) replaceWith, "replaceWith");
        kotlin.jvm.internal.p.g((Object) level, "level");
        i8.c item2 = G7.k$a.B;
        i8.f item3 = K7.f.d;
        o8.v item4 = new o8.v(replaceWith);
        e7.n item5 = e7.t.a((Object) item3, (Object) item4);
        i8.f item6 = K7.f.e;
        java.util.List list = f7.q.m();
        K7.f$a item7 = new K7.f$a(item);
        o8.b item8 = new o8.b(list, (kotlin.jvm.functions.Function1) item7);
        e7.n item9 = e7.t.a((Object) item6, (Object) item8);
        e7.n[] array = new e7.n[] {item5, item9};
        java.util.Map map = f7.L.k(array);
        K7.j item10 = new K7.j(item, item2, map, false, 8, (kotlin.jvm.internal.h) null);
        i8.c item11 = G7.k$a.y;
        i8.f item12 = K7.f.a;
        o8.v item13 = new o8.v(message);
        e7.n item14 = e7.t.a((Object) item12, (Object) item13);
        i8.f item15 = K7.f.b;
        o8.a item16 = new o8.a((K7.c) item10);
        e7.n item17 = e7.t.a((Object) item15, (Object) item16);
        i8.f item18 = K7.f.c;
        i8.c item19 = G7.k$a.A;
        i8.b item20 = i8.b.m(item19);
        kotlin.jvm.internal.p.f((Object) item20, "topLevel(...)");
        i8.f item21 = i8.f.j(level);
        kotlin.jvm.internal.p.f((Object) item21, "identifier(...)");
        o8.j item22 = new o8.j(item20, item21);
        e7.n item23 = e7.t.a((Object) item18, (Object) item22);
        e7.n[] array2 = new e7.n[] {item14, item17, item23};
        java.util.Map map2 = f7.L.k(array2);
        K7.j item24 = new K7.j(item, item11, map2, flag);
        return item24;
    }

    public static K7.c b(G7.h item, String text, String text2, String text3, boolean flag, int value, Object object) {
        int value2 = (value & 2);
        if (value2 == 0) {
            int value3 = (value & 4);
            if (value3 == 0) {
                int value4 = (value & 8);
                if (value4 == 0) {
                    return K7.f.a(item, text, text2, text3, flag);
                }
                return K7.f.a(item, text, text2, text3, false);
            }
            int value5 = (value & 8);
            if (value5 == 0) {
                return K7.f.a(item, text, text2, "WARNING", flag);
            }
            return K7.f.a(item, text, text2, "WARNING", false);
        }
        int value6 = (value & 4);
        if (value6 == 0) {
            int value7 = (value & 8);
            if (value7 == 0) {
                return K7.f.a(item, text, "", text3, flag);
            }
            return K7.f.a(item, text, "", text3, false);
        }
        int value8 = (value & 8);
        if (value8 == 0) {
            return K7.f.a(item, text, "", "WARNING", flag);
        }
        return K7.f.a(item, text, "", "WARNING", false);
    }
}
