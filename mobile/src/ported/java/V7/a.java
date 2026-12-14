package V7;

/** context.kt */
public final class a {
    private a() {}

    public static final V7.g a(V7.g item, J7.m item2, Z7.z item3, int value, e7.g item4) {
        V7.b item5 = item.a();
        if (item3 == null) {
            V7.k item6 = item.f();
            return new V7.g(item5, item6, item4);
        }
        V7.h item7 = new V7.h(item, item2, item3, value);
        return new V7.g(item5, (V7.k) item7, item4);
    }

    public static final V7.g b(V7.g item, V7.k typeParameterResolver) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) typeParameterResolver, "typeParameterResolver");
        V7.b item2 = item.a();
        e7.g item3 = item.c();
        return new V7.g(item2, typeParameterResolver, item3);
    }

    public static final V7.g c(V7.g item, J7.g containingDeclaration, Z7.z item2, int value) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) containingDeclaration, "containingDeclaration");
        e7.k item3 = e7.k.NONE;
        V7.a$a item4 = new V7.a$a(item, containingDeclaration);
        e7.g item5 = e7.h.a(item3, (t7.a) item4);
        return V7.a.a(item, (J7.m) containingDeclaration, item2, value, item5);
    }

    public static V7.g d(V7.g item, J7.g item2, Z7.z item3, int value, int value2, Object object) {
        int value3 = (value2 & 2);
        if (value3 == 0) {
            int value4 = (value2 & 4);
            if (value4 == 0) {
                return V7.a.c(item, item2, item3, value);
            }
            return V7.a.c(item, item2, item3, 0);
        }
        int value5 = (value2 & 4);
        if (value5 == 0) {
            return V7.a.c(item, item2, (Z7.z) null, value);
        }
        return V7.a.c(item, item2, (Z7.z) null, 0);
    }

    public static final V7.g e(V7.g item, J7.m containingDeclaration, Z7.z typeParameterOwner, int value) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.p.g((Object) typeParameterOwner, "typeParameterOwner");
        e7.g item2 = item.c();
        return V7.a.a(item, containingDeclaration, typeParameterOwner, value, item2);
    }

    public static V7.g f(V7.g item, J7.m item2, Z7.z item3, int value, int value2, Object object) {
        int value3 = (value2 & 4);
        if (value3 == 0) {
            return V7.a.e(item, item2, item3, value);
        }
        return V7.a.e(item, item2, item3, 0);
    }

    public static final S7.y g(V7.g item, K7.g additionalAnnotations) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) additionalAnnotations, "additionalAnnotations");
        V7.b item2 = item.a();
        S7.d item3 = item2.a();
        S7.y item4 = item.b();
        return ((S7.a) item3).c(item4, (Iterable) additionalAnnotations);
    }

    public static final V7.g h(V7.g item, K7.g additionalAnnotations) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) additionalAnnotations, "additionalAnnotations");
        boolean flag = additionalAnnotations.isEmpty();
        if (!flag) {
            V7.b item2 = item.a();
            V7.k item3 = item.f();
            e7.k item4 = e7.k.NONE;
            V7.a$b item5 = new V7.a$b(item, additionalAnnotations);
            e7.g item6 = e7.h.a(item4, (t7.a) item5);
            V7.g item7 = new V7.g(item2, item3, item6);
            return item7;
        }
        return item;
    }

    public static final V7.g i(V7.g item, V7.b components) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) components, "components");
        V7.k item2 = item.f();
        e7.g item3 = item.c();
        return new V7.g(components, item2, item3);
    }
}
