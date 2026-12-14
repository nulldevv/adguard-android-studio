package S7;

/** AnnotationQualifiersFqNames.kt */
public final class c {
    public static final i8.c a;
    public static final i8.c b;
    public static final i8.c c;
    public static final i8.c d;
    public static final java.util.List e;
    public static final java.util.Map f;
    public static final java.util.Map g;
    public static final java.util.Set h;

    private c() {}

    static {
        i8.c item = new i8.c("javax.annotation.meta.TypeQualifierNickname");
        a = item;
        i8.c item2 = new i8.c("javax.annotation.meta.TypeQualifier");
        b = item2;
        i8.c item3 = new i8.c("javax.annotation.meta.TypeQualifierDefault");
        c = item3;
        i8.c item4 = new i8.c("kotlin.annotations.jvm.UnderMigration");
        d = item4;
        S7.b item5 = S7.b.FIELD;
        S7.b item6 = S7.b.METHOD_RETURN_TYPE;
        S7.b item7 = S7.b.VALUE_PARAMETER;
        S7.b item8 = S7.b.TYPE_PARAMETER_BOUNDS;
        S7.b item9 = S7.b.TYPE_USE;
        S7.b[] array = new S7.b[] {item5, item6, item7, item8, item9};
        java.util.List list = f7.q.p((Object[]) array);
        e = list;
        i8.c item10 = S7.C.l();
        a8.h item11 = a8.h.NOT_NULL;
        a8.i item12 = new a8.i(item11, false, 2, (kotlin.jvm.internal.h) null);
        S7.r item13 = new S7.r(item12, (java.util.Collection) list, false);
        e7.n item14 = e7.t.a((Object) item10, (Object) item13);
        i8.c item15 = S7.C.i();
        a8.i item16 = new a8.i(item11, false, 2, (kotlin.jvm.internal.h) null);
        S7.r item17 = new S7.r(item16, (java.util.Collection) list, false);
        e7.n item18 = e7.t.a((Object) item15, (Object) item17);
        e7.n[] array2 = new e7.n[] {item14, item18};
        java.util.Map map = f7.L.k(array2);
        f = map;
        i8.c item19 = new i8.c("javax.annotation.ParametersAreNullableByDefault");
        a8.h item20 = a8.h.NULLABLE;
        a8.i item21 = new a8.i(item20, false, 2, (kotlin.jvm.internal.h) null);
        java.util.List list2 = f7.q.e((Object) item7);
        S7.r item22 = new S7.r(item21, (java.util.Collection) list2, false, 4, (kotlin.jvm.internal.h) null);
        e7.n item23 = e7.t.a((Object) item19, (Object) item22);
        i8.c item24 = new i8.c("javax.annotation.ParametersAreNonnullByDefault");
        a8.i item25 = new a8.i(item11, false, 2, (kotlin.jvm.internal.h) null);
        java.util.List list3 = f7.q.e((Object) item7);
        S7.r item26 = new S7.r(item25, (java.util.Collection) list3, false, 4, (kotlin.jvm.internal.h) null);
        e7.n item27 = e7.t.a((Object) item24, (Object) item26);
        e7.n[] array3 = new e7.n[] {item23, item27};
        java.util.Map map2 = f7.L.k(array3);
        java.util.Map map3 = f7.L.p(map2, map);
        g = map3;
        i8.c item28 = S7.C.f();
        i8.c item29 = S7.C.e();
        i8.c[] array4 = new i8.c[] {item28, item29};
        java.util.Set set = f7.V.i((Object[]) array4);
        h = set;
    }

    public static final java.util.Map a() {
        return S7.c.g;
    }

    public static final java.util.Set b() {
        return S7.c.h;
    }

    public static final java.util.Map c() {
        return S7.c.f;
    }

    public static final i8.c d() {
        return S7.c.d;
    }

    public static final i8.c e() {
        return S7.c.c;
    }

    public static final i8.c f() {
        return S7.c.b;
    }

    public static final i8.c g() {
        return S7.c.a;
    }
}
