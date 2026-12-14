package b8;

/** DeserializationComponentsForJava.kt */
public final class i {
    private i() {}

    public static final b8.h a(J7.H module, z8.n item, J7.K item2, V7.f item3, b8.r item4, b8.j item5, w8.r item6, h8.e item7) {
        kotlin.jvm.internal.p.g((Object) module, "module");
        kotlin.jvm.internal.p.g((Object) item, "storageManager");
        kotlin.jvm.internal.p.g((Object) item2, "notFoundClasses");
        kotlin.jvm.internal.p.g((Object) item3, "lazyJavaPackageFragmentProvider");
        kotlin.jvm.internal.p.g((Object) item4, "reflectKotlinClassFinder");
        kotlin.jvm.internal.p.g((Object) item5, "deserializedDescriptorResolver");
        kotlin.jvm.internal.p.g((Object) item6, "errorReporter");
        kotlin.jvm.internal.p.g((Object) item7, "jvmMetadataVersion");
        b8.k item8 = new b8.k(item4, item5);
        b8.e item9 = b8.f.a(module, item2, item, item4, item7);
        w8.l$a item10 = w8.l$a.a;
        R7.c$a item11 = R7.c$a.a;
        w8.j$a item12 = w8.j.a;
        w8.j item13 = item12.a();
        B8.l$a item14 = B8.l.b;
        B8.m item15 = item14.a();
        A8.o item16 = A8.o.a;
        java.util.List list = f7.q.e((Object) item16);
        D8.a item17 = new D8.a(list);
        b8.h item18 = new b8.h(item, module, (w8.l) item10, item8, item9, item3, item2, item6, (R7.c) item11, item13, (B8.l) item15, item17);
        return item18;
    }

    public static final V7.f b(S7.p item, J7.H item2, z8.n item3, J7.K item4, b8.r item5, b8.j item6, w8.r item7, Y7.b item8, V7.i item9, b8.z item10) {
        kotlin.jvm.internal.p.g((Object) item, "javaClassFinder");
        kotlin.jvm.internal.p.g((Object) item2, "module");
        kotlin.jvm.internal.p.g((Object) item3, "storageManager");
        kotlin.jvm.internal.p.g((Object) item4, "notFoundClasses");
        kotlin.jvm.internal.p.g((Object) item5, "reflectKotlinClassFinder");
        kotlin.jvm.internal.p.g((Object) item6, "deserializedDescriptorResolver");
        kotlin.jvm.internal.p.g((Object) item7, "errorReporter");
        kotlin.jvm.internal.p.g((Object) item8, "javaSourceElementFactory");
        kotlin.jvm.internal.p.g((Object) item9, "singleModuleClassResolver");
        kotlin.jvm.internal.p.g((Object) item10, "packagePartProvider");
        T7.j item11 = T7.j.a;
        kotlin.jvm.internal.p.f((Object) item11, "DO_NOTHING");
        T7.g item12 = T7.g.a;
        kotlin.jvm.internal.p.f((Object) item12, "EMPTY");
        T7.f$a item13 = T7.f$a.a;
        java.util.List list = f7.q.m();
        s8.b item14 = new s8.b(item3, (Iterable) list);
        J7.e0$a item15 = J7.e0$a.a;
        R7.c$a item16 = R7.c$a.a;
        G7.j item17 = new G7.j(item2, item4);
        S7.x$b item18 = S7.x.d;
        S7.x item19 = item18.a();
        S7.d item20 = new S7.d(item19);
        V7.c$a item21 = V7.c$a.a;
        a8.d item22 = new a8.d((V7.c) item21);
        a8.l item23 = new a8.l(item22);
        S7.q$a item24 = S7.q$a.a;
        B8.l$a item25 = B8.l.b;
        B8.m item26 = item25.a();
        S7.x item27 = item18.a();
        b8.i$a item28 = new b8.i$a();
        V7.b item29 = new V7.b(item3, item, item5, item6, item11, item7, item12, (T7.f) item13, (s8.a) item14, item8, item9, item10, (J7.e0) item15, (R7.c) item16, item2, item17, item20, item23, (S7.q) item24, (V7.c) item21, (B8.l) item26, item27, (S7.u) item28, (r8.f) null, 0x800000, (kotlin.jvm.internal.h) null);
        return new V7.f(item29);
    }

    public static V7.f c(S7.p item, J7.H item2, z8.n item3, J7.K item4, b8.r item5, b8.j item6, w8.r item7, Y7.b item8, V7.i item9, b8.z item10, int value, Object object) {
        int value2 = (value & 512);
        if (value2 == 0) {
            return b8.i.b(item, item2, item3, item4, item5, item6, item7, item8, item9, item10);
        }
        b8.z$a item11 = b8.z$a.a;
        return b8.i.b(item, item2, item3, item4, item5, item6, item7, item8, item9, (b8.z) item11);
    }
}
