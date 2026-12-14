package Q6;

/** JvmBuiltInsPackageFragmentProvider.kt */
public final class k extends E7.a {
    public static final Q6.k$a f;

    static {
        Q6.k$a item = new Q6.k$a((kotlin.jvm.internal.h) null);
        f = item;
    }

    public k(H7.n item, j7.r item2, R6.H item3, R6.K item4, T6.a item5, T6.c item6, E7.l item7, J7.l item8, A7.a item9) {
        super(item, (E7.v) item2, item3);
        kotlin.jvm.internal.p.f((Object) item, "storageManager");
        kotlin.jvm.internal.p.f((Object) item2, "finder");
        kotlin.jvm.internal.p.f((Object) item3, "moduleDescriptor");
        kotlin.jvm.internal.p.f((Object) item4, "notFoundClasses");
        kotlin.jvm.internal.p.f((Object) item5, "additionalClassPartsProvider");
        kotlin.jvm.internal.p.f((Object) item6, "platformDependentDeclarationFilter");
        kotlin.jvm.internal.p.f((Object) item7, "deserializationConfiguration");
        kotlin.jvm.internal.p.f((Object) item8, "kotlinTypeChecker");
        kotlin.jvm.internal.p.f((Object) item9, "samConversionResolver");
        E7.n item10 = new E7.n((R6.M) this);
        F7.a item11 = F7.a.r;
        E7.d item12 = new E7.d(item3, item4, (D7.a) item11);
        E7.w$a item13 = E7.w$a.a;
        E7.r item14 = E7.r.a;
        kotlin.jvm.internal.p.e((Object) item14, "DO_NOTHING");
        Z6.c$a item15 = Z6.c$a.a;
        E7.s$a item16 = E7.s$a.a;
        P6.a item17 = new P6.a(item, item3);
        Q6.e item18 = new Q6.e(item, item3, (kotlin.jvm.functions.Function1) null, 4, (kotlin.jvm.internal.h) null);
        T6.b[] array = new T6.b[2];
        array[0] = item17;
        array[1] = item18;
        java.util.List list = n6.q.p((Object[]) array);
        E7.j$a item19 = E7.j.a;
        E7.j item20 = item19.a();
        s7.g item21 = ((D7.a) item11).e();
        E7.u item22 = E7.u.a;
        E7.k item23 = new E7.k(item, item3, item7, (E7.h) item10, (E7.c) item12, (R6.M) this, (E7.w) item13, item14, (Z6.c) item15, (E7.s) item16, (Iterable) list, item4, item20, item5, item6, item21, item8, item9, (java.util.List) null, (E7.q) item22, 0x40000, (kotlin.jvm.internal.h) null);
        this.i(item23);
    }

    public E7.o d(q7.c fqName) {
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        E7.v item = this.f();
        java.io.InputStream inputStream = item.c(fqName);
        if (inputStream == null) {
            return null;
        }
        F7.c$a item2 = F7.c.v;
        H7.n item3 = this.h();
        R6.H item4 = this.g();
        F7.c item5 = item2.a(fqName, item3, item4, inputStream, false);
        return item5;
    }
}
