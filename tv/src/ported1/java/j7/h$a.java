package j7;

/** DeserializationComponentsForJava.kt */
public final class h$a {
    public h$a() {}

    public h$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final j7.h$a$a a(j7.r item, j7.r item2, a7.p item3, String text, E7.r item4, g7.b item5) {
        kotlin.jvm.internal.p.f((Object) item, "kotlinClassFinder");
        kotlin.jvm.internal.p.f((Object) item2, "jvmBuiltInsKotlinClassFinder");
        kotlin.jvm.internal.p.f((Object) item3, "javaClassFinder");
        kotlin.jvm.internal.p.f((Object) text, "moduleName");
        kotlin.jvm.internal.p.f((Object) item4, "errorReporter");
        kotlin.jvm.internal.p.f((Object) item5, "javaSourceElementFactory");
        H7.f item6 = new H7.f("DeserializationComponentsForJava.ModuleData");
        Q6.f$a item7 = Q6.f$a.FROM_DEPENDENCIES;
        Q6.f item8 = new Q6.f((H7.n) item6, item7);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((char) 60);
        stringBuilder.append(text);
        stringBuilder.append((char) 62);
        String text2 = stringBuilder.toString();
        q7.f item9 = q7.f.m(text2);
        kotlin.jvm.internal.p.e((Object) item9, "special(...)");
        U6.x item10 = new U6.x(item9, (H7.n) item6, (O6.h) item8, (r7.a) null, (java.util.Map) null, (q7.f) null, 56, (kotlin.jvm.internal.h) null);
        ((O6.h) item8).E0(item10);
        item8.J0((R6.H) item10, true);
        j7.j item11 = new j7.j();
        d7.j item12 = new d7.j();
        R6.K item13 = new R6.K((H7.n) item6, (R6.H) item10);
        d7.f item14 = j7.i.c(item3, (R6.H) item10, (H7.n) item6, item13, item, item11, item4, item5, (d7.i) item12, (j7.z) null, 512, (Object) null);
        p7.e item15 = p7.e.i;
        j7.h item16 = j7.i.a((R6.H) item10, (H7.n) item6, item13, item14, item, item11, item4, item15);
        item11.n(item16);
        b7.g item17 = b7.g.a;
        kotlin.jvm.internal.p.e((Object) item17, "EMPTY");
        z7.c item18 = new z7.c(item14, item17);
        item12.c(item18);
        Q6.i item19 = item8.I0();
        Q6.i item20 = item8.I0();
        E7.l$a item21 = E7.l$a.a;
        J7.l$a item22 = J7.l.b;
        J7.m item23 = item22.a();
        java.util.List list = n6.q.m();
        A7.b item24 = new A7.b((H7.n) item6, (Iterable) list);
        Q6.k item25 = new Q6.k((H7.n) item6, item2, (R6.H) item10, item13, (T6.a) item19, (T6.c) item20, (E7.l) item21, (J7.l) item23, (A7.a) item24);
        U6.x[] array = new U6.x[] {item10};
        item10.V0(array);
        d7.f item26 = item18.a();
        R6.P[] array2 = new R6.P[2];
        array2[0] = item26;
        array2[1] = item25;
        java.util.List list2 = n6.q.p((Object[]) array2);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("CompositeProvider@RuntimeModuleData for ");
        stringBuilder2.append((Object) item10);
        String text3 = stringBuilder2.toString();
        U6.i item27 = new U6.i(list2, text3);
        item10.P0((R6.M) item27);
        return new j7.h$a$a(item16, item11);
    }
}
