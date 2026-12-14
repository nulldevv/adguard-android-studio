package d7;

/** context.kt */
public final class a {
    private a() {}

    public static final d7.g a(d7.g item, R6.m item2, h7.z item3, int value, m6.g item4) {
        d7.b item5 = item.a();
        if (item3 == null) {
            d7.k item6 = item.f();
            return new d7.g(item5, item6, item4);
        }
        d7.h item7 = new d7.h(item, item2, item3, value);
        return new d7.g(item5, (d7.k) item7, item4);
    }

    public static final d7.g b(d7.g item, d7.k typeParameterResolver) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) typeParameterResolver, "typeParameterResolver");
        d7.b item2 = item.a();
        m6.g item3 = item.c();
        return new d7.g(item2, typeParameterResolver, item3);
    }

    public static final d7.g c(d7.g item, R6.g containingDeclaration, h7.z item2, int value) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) containingDeclaration, "containingDeclaration");
        m6.k item3 = m6.k.NONE;
        d7.a$a item4 = new d7.a$a(item, containingDeclaration);
        m6.g item5 = m6.h.b(item3, (B6.a) item4);
        return d7.a.a(item, (R6.m) containingDeclaration, item2, value, item5);
    }

    public static d7.g d(d7.g item, R6.g item2, h7.z item3, int value, int value2, Object object) {
        int value3 = (value2 & 2);
        if (value3 == 0) {
            int value4 = (value2 & 4);
            if (value4 == 0) {
                return d7.a.c(item, item2, item3, value);
            }
            return d7.a.c(item, item2, item3, 0);
        }
        int value5 = (value2 & 4);
        if (value5 == 0) {
            return d7.a.c(item, item2, (h7.z) null, value);
        }
        return d7.a.c(item, item2, (h7.z) null, 0);
    }

    public static final d7.g e(d7.g item, R6.m containingDeclaration, h7.z typeParameterOwner, int value) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.p.f((Object) typeParameterOwner, "typeParameterOwner");
        m6.g item2 = item.c();
        return d7.a.a(item, containingDeclaration, typeParameterOwner, value, item2);
    }

    public static d7.g f(d7.g item, R6.m item2, h7.z item3, int value, int value2, Object object) {
        int value3 = (value2 & 4);
        if (value3 == 0) {
            return d7.a.e(item, item2, item3, value);
        }
        return d7.a.e(item, item2, item3, 0);
    }

    public static final a7.y g(d7.g item, S6.g additionalAnnotations) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) additionalAnnotations, "additionalAnnotations");
        d7.b item2 = item.a();
        a7.d item3 = item2.a();
        a7.y item4 = item.b();
        return ((a7.a) item3).c(item4, (Iterable) additionalAnnotations);
    }

    public static final d7.g h(d7.g item, S6.g additionalAnnotations) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) additionalAnnotations, "additionalAnnotations");
        boolean flag = additionalAnnotations.isEmpty();
        if (!flag) {
            d7.b item2 = item.a();
            d7.k item3 = item.f();
            m6.k item4 = m6.k.NONE;
            d7.a$b item5 = new d7.a$b(item, additionalAnnotations);
            m6.g item6 = m6.h.b(item4, (B6.a) item5);
            d7.g item7 = new d7.g(item2, item3, item6);
            return item7;
        }
        return item;
    }

    public static final d7.g i(d7.g item, d7.b components) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) components, "components");
        d7.k item2 = item.f();
        m6.g item3 = item.c();
        return new d7.g(components, item2, item3);
    }
}
