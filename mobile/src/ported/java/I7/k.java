package I7;

/** JvmBuiltInsPackageFragmentProvider.kt */
public final class k extends w8.a {
    public static final I7.k$a f;

    static {
        I7.k$a item = new I7.k$a((kotlin.jvm.internal.h) null);
        f = item;
    }

    public k(z8.n item, b8.r item2, J7.H item3, J7.K item4, L7.a item5, L7.c item6, w8.l item7, B8.l item8, s8.a item9) {
        super(item, (w8.v) item2, item3);
        kotlin.jvm.internal.p.g((Object) item, "storageManager");
        kotlin.jvm.internal.p.g((Object) item2, "finder");
        kotlin.jvm.internal.p.g((Object) item3, "moduleDescriptor");
        kotlin.jvm.internal.p.g((Object) item4, "notFoundClasses");
        kotlin.jvm.internal.p.g((Object) item5, "additionalClassPartsProvider");
        kotlin.jvm.internal.p.g((Object) item6, "platformDependentDeclarationFilter");
        kotlin.jvm.internal.p.g((Object) item7, "deserializationConfiguration");
        kotlin.jvm.internal.p.g((Object) item8, "kotlinTypeChecker");
        kotlin.jvm.internal.p.g((Object) item9, "samConversionResolver");
        w8.n item10 = new w8.n((J7.M) this);
        x8.a item11 = x8.a.r;
        w8.d item12 = new w8.d(item3, item4, (v8.a) item11);
        w8.w$a item13 = w8.w$a.a;
        w8.r item14 = w8.r.a;
        kotlin.jvm.internal.p.f((Object) item14, "DO_NOTHING");
        R7.c$a item15 = R7.c$a.a;
        w8.s$a item16 = w8.s$a.a;
        H7.a item17 = new H7.a(item, item3);
        I7.e item18 = new I7.e(item, item3, (kotlin.jvm.functions.Function1) null, 4, (kotlin.jvm.internal.h) null);
        L7.b[] array = new L7.b[2];
        array[0] = item17;
        array[1] = item18;
        java.util.List list = f7.q.p((Object[]) array);
        w8.j$a item19 = w8.j.a;
        w8.j item20 = item19.a();
        k8.g item21 = ((v8.a) item11).e();
        w8.u item22 = w8.u.a;
        w8.k item23 = new w8.k(item, item3, item7, (w8.h) item10, (w8.c) item12, (J7.M) this, (w8.w) item13, item14, (R7.c) item15, (w8.s) item16, (Iterable) list, item4, item20, item5, item6, item21, item8, item9, (java.util.List) null, (w8.q) item22, 0x40000, (kotlin.jvm.internal.h) null);
        this.i(item23);
    }

    public w8.o d(i8.c fqName) {
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        w8.v item = this.f();
        java.io.InputStream inputStream = item.c(fqName);
        if (inputStream == null) {
            return null;
        }
        x8.c$a item2 = x8.c.v;
        z8.n item3 = this.h();
        J7.H item4 = this.g();
        x8.c item5 = item2.a(fqName, item3, item4, inputStream, false);
        return item5;
    }
}
