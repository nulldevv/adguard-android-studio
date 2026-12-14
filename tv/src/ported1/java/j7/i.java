package j7;

/** DeserializationComponentsForJava.kt */
public final class i {
    private i() {}

    public static final j7.h a(R6.H module, H7.n item, R6.K item2, d7.f item3, j7.r item4, j7.j item5, E7.r item6, p7.e item7) {
        kotlin.jvm.internal.p.f((Object) module, "module");
        kotlin.jvm.internal.p.f((Object) item, "storageManager");
        kotlin.jvm.internal.p.f((Object) item2, "notFoundClasses");
        kotlin.jvm.internal.p.f((Object) item3, "lazyJavaPackageFragmentProvider");
        kotlin.jvm.internal.p.f((Object) item4, "reflectKotlinClassFinder");
        kotlin.jvm.internal.p.f((Object) item5, "deserializedDescriptorResolver");
        kotlin.jvm.internal.p.f((Object) item6, "errorReporter");
        kotlin.jvm.internal.p.f((Object) item7, "jvmMetadataVersion");
        j7.k item8 = new j7.k(item4, item5);
        j7.e item9 = j7.f.a(module, item2, item, item4, item7);
        E7.l$a item10 = E7.l$a.a;
        Z6.c$a item11 = Z6.c$a.a;
        E7.j$a item12 = E7.j.a;
        E7.j item13 = item12.a();
        J7.l$a item14 = J7.l.b;
        J7.m item15 = item14.a();
        I7.o item16 = I7.o.a;
        java.util.List list = n6.q.e((Object) item16);
        L7.a item17 = new L7.a(list);
        j7.h item18 = new j7.h(item, module, (E7.l) item10, item8, item9, item3, item2, item6, (Z6.c) item11, item13, (J7.l) item15, item17);
        return item18;
    }

    public static final d7.f b(a7.p item, R6.H item2, H7.n item3, R6.K item4, j7.r item5, j7.j item6, E7.r item7, g7.b item8, d7.i item9, j7.z item10) {
        kotlin.jvm.internal.p.f((Object) item, "javaClassFinder");
        kotlin.jvm.internal.p.f((Object) item2, "module");
        kotlin.jvm.internal.p.f((Object) item3, "storageManager");
        kotlin.jvm.internal.p.f((Object) item4, "notFoundClasses");
        kotlin.jvm.internal.p.f((Object) item5, "reflectKotlinClassFinder");
        kotlin.jvm.internal.p.f((Object) item6, "deserializedDescriptorResolver");
        kotlin.jvm.internal.p.f((Object) item7, "errorReporter");
        kotlin.jvm.internal.p.f((Object) item8, "javaSourceElementFactory");
        kotlin.jvm.internal.p.f((Object) item9, "singleModuleClassResolver");
        kotlin.jvm.internal.p.f((Object) item10, "packagePartProvider");
        b7.j item11 = b7.j.a;
        kotlin.jvm.internal.p.e((Object) item11, "DO_NOTHING");
        b7.g item12 = b7.g.a;
        kotlin.jvm.internal.p.e((Object) item12, "EMPTY");
        b7.f$a item13 = b7.f$a.a;
        java.util.List list = n6.q.m();
        A7.b item14 = new A7.b(item3, (Iterable) list);
        R6.e0$a item15 = R6.e0$a.a;
        Z6.c$a item16 = Z6.c$a.a;
        O6.j item17 = new O6.j(item2, item4);
        a7.x$b item18 = a7.x.d;
        a7.x item19 = item18.a();
        a7.d item20 = new a7.d(item19);
        d7.c$a item21 = d7.c$a.a;
        i7.d item22 = new i7.d((d7.c) item21);
        i7.l item23 = new i7.l(item22);
        a7.q$a item24 = a7.q$a.a;
        J7.l$a item25 = J7.l.b;
        J7.m item26 = item25.a();
        a7.x item27 = item18.a();
        j7.i$a item28 = new j7.i$a();
        d7.b item29 = new d7.b(item3, item, item5, item6, item11, item7, item12, (b7.f) item13, (A7.a) item14, item8, item9, item10, (R6.e0) item15, (Z6.c) item16, item2, item17, item20, item23, (a7.q) item24, (d7.c) item21, (J7.l) item26, item27, (a7.u) item28, (z7.f) null, 0x800000, (kotlin.jvm.internal.h) null);
        return new d7.f(item29);
    }

    public static d7.f c(a7.p item, R6.H item2, H7.n item3, R6.K item4, j7.r item5, j7.j item6, E7.r item7, g7.b item8, d7.i item9, j7.z item10, int value, Object object) {
        int value2 = (value & 512);
        if (value2 == 0) {
            return j7.i.b(item, item2, item3, item4, item5, item6, item7, item8, item9, item10);
        }
        j7.z$a item11 = j7.z$a.a;
        return j7.i.b(item, item2, item3, item4, item5, item6, item7, item8, item9, (j7.z) item11);
    }
}
