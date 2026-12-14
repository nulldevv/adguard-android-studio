package b8;

/** DeserializationComponentsForJava.kt */
public final class h$a {
    public h$a() {}

    public h$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final b8.h$a$a a(b8.r item, b8.r item2, S7.p item3, String text, w8.r item4, Y7.b item5) {
        kotlin.jvm.internal.p.g((Object) item, "kotlinClassFinder");
        kotlin.jvm.internal.p.g((Object) item2, "jvmBuiltInsKotlinClassFinder");
        kotlin.jvm.internal.p.g((Object) item3, "javaClassFinder");
        kotlin.jvm.internal.p.g((Object) text, "moduleName");
        kotlin.jvm.internal.p.g((Object) item4, "errorReporter");
        kotlin.jvm.internal.p.g((Object) item5, "javaSourceElementFactory");
        z8.f item6 = new z8.f("DeserializationComponentsForJava.ModuleData");
        I7.f$a item7 = I7.f$a.FROM_DEPENDENCIES;
        I7.f item8 = new I7.f((z8.n) item6, item7);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((char) 60);
        stringBuilder.append(text);
        stringBuilder.append((char) 62);
        String text2 = stringBuilder.toString();
        i8.f item9 = i8.f.m(text2);
        kotlin.jvm.internal.p.f((Object) item9, "special(...)");
        M7.x item10 = new M7.x(item9, (z8.n) item6, (G7.h) item8, (j8.a) null, (java.util.Map) null, (i8.f) null, 56, (kotlin.jvm.internal.h) null);
        ((G7.h) item8).E0(item10);
        item8.J0((J7.H) item10, true);
        b8.j item11 = new b8.j();
        V7.j item12 = new V7.j();
        J7.K item13 = new J7.K((z8.n) item6, (J7.H) item10);
        V7.f item14 = b8.i.c(item3, (J7.H) item10, (z8.n) item6, item13, item, item11, item4, item5, (V7.i) item12, (b8.z) null, 512, (Object) null);
        h8.e item15 = h8.e.i;
        b8.h item16 = b8.i.a((J7.H) item10, (z8.n) item6, item13, item14, item, item11, item4, item15);
        item11.m(item16);
        T7.g item17 = T7.g.a;
        kotlin.jvm.internal.p.f((Object) item17, "EMPTY");
        r8.c item18 = new r8.c(item14, item17);
        item12.c(item18);
        I7.i item19 = item8.I0();
        I7.i item20 = item8.I0();
        w8.l$a item21 = w8.l$a.a;
        B8.l$a item22 = B8.l.b;
        B8.m item23 = item22.a();
        java.util.List list = f7.q.m();
        s8.b item24 = new s8.b((z8.n) item6, (Iterable) list);
        I7.k item25 = new I7.k((z8.n) item6, item2, (J7.H) item10, item13, (L7.a) item19, (L7.c) item20, (w8.l) item21, (B8.l) item23, (s8.a) item24);
        M7.x[] array = new M7.x[] {item10};
        item10.V0(array);
        V7.f item26 = item18.a();
        J7.P[] array2 = new J7.P[2];
        array2[0] = item26;
        array2[1] = item25;
        java.util.List list2 = f7.q.p((Object[]) array2);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("CompositeProvider@RuntimeModuleData for ");
        stringBuilder2.append((Object) item10);
        String text3 = stringBuilder2.toString();
        M7.i item27 = new M7.i(list2, text3);
        item10.P0((J7.M) item27);
        return new b8.h$a$a(item16, item11);
    }
}
