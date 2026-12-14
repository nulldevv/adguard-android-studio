package a7;

/** AnnotationQualifiersFqNames.kt */
public final class c {
    public static final q7.c a;
    public static final q7.c b;
    public static final q7.c c;
    public static final q7.c d;
    public static final java.util.List e;
    public static final java.util.Map f;
    public static final java.util.Map g;
    public static final java.util.Set h;

    private c() {}

    static {
        q7.c item = new q7.c("javax.annotation.meta.TypeQualifierNickname");
        a = item;
        q7.c item2 = new q7.c("javax.annotation.meta.TypeQualifier");
        b = item2;
        q7.c item3 = new q7.c("javax.annotation.meta.TypeQualifierDefault");
        c = item3;
        q7.c item4 = new q7.c("kotlin.annotations.jvm.UnderMigration");
        d = item4;
        a7.b item5 = a7.b.FIELD;
        a7.b item6 = a7.b.METHOD_RETURN_TYPE;
        a7.b item7 = a7.b.VALUE_PARAMETER;
        a7.b item8 = a7.b.TYPE_PARAMETER_BOUNDS;
        a7.b item9 = a7.b.TYPE_USE;
        a7.b[] array = new a7.b[] {item5, item6, item7, item8, item9};
        java.util.List list = n6.q.p((Object[]) array);
        e = list;
        q7.c item10 = a7.C.l();
        i7.h item11 = i7.h.NOT_NULL;
        i7.i item12 = new i7.i(item11, false, 2, (kotlin.jvm.internal.h) null);
        a7.r item13 = new a7.r(item12, (java.util.Collection) list, false);
        m6.n item14 = m6.t.a((Object) item10, (Object) item13);
        q7.c item15 = a7.C.i();
        i7.i item16 = new i7.i(item11, false, 2, (kotlin.jvm.internal.h) null);
        a7.r item17 = new a7.r(item16, (java.util.Collection) list, false);
        m6.n item18 = m6.t.a((Object) item15, (Object) item17);
        m6.n[] array2 = new m6.n[] {item14, item18};
        java.util.Map map = n6.L.k(array2);
        f = map;
        q7.c item19 = new q7.c("javax.annotation.ParametersAreNullableByDefault");
        i7.h item20 = i7.h.NULLABLE;
        i7.i item21 = new i7.i(item20, false, 2, (kotlin.jvm.internal.h) null);
        java.util.List list2 = n6.q.e((Object) item7);
        a7.r item22 = new a7.r(item21, (java.util.Collection) list2, false, 4, (kotlin.jvm.internal.h) null);
        m6.n item23 = m6.t.a((Object) item19, (Object) item22);
        q7.c item24 = new q7.c("javax.annotation.ParametersAreNonnullByDefault");
        i7.i item25 = new i7.i(item11, false, 2, (kotlin.jvm.internal.h) null);
        java.util.List list3 = n6.q.e((Object) item7);
        a7.r item26 = new a7.r(item25, (java.util.Collection) list3, false, 4, (kotlin.jvm.internal.h) null);
        m6.n item27 = m6.t.a((Object) item24, (Object) item26);
        m6.n[] array3 = new m6.n[] {item23, item27};
        java.util.Map map2 = n6.L.k(array3);
        java.util.Map map3 = n6.L.o(map2, map);
        g = map3;
        q7.c item28 = a7.C.f();
        q7.c item29 = a7.C.e();
        q7.c[] array4 = new q7.c[] {item28, item29};
        java.util.Set set = n6.V.i((Object[]) array4);
        h = set;
    }

    public static final java.util.Map a() {
        return a7.c.g;
    }

    public static final java.util.Set b() {
        return a7.c.h;
    }

    public static final java.util.Map c() {
        return a7.c.f;
    }

    public static final q7.c d() {
        return a7.c.d;
    }

    public static final q7.c e() {
        return a7.c.c;
    }

    public static final q7.c f() {
        return a7.c.b;
    }

    public static final q7.c g() {
        return a7.c.a;
    }
}
