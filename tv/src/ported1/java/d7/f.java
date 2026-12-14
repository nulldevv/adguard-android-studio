package d7;

/** LazyJavaPackageFragmentProvider.kt */
public final class f implements R6.P {
    public final d7.g a;
    public final H7.a b;

    public f(d7.b components) {
        kotlin.jvm.internal.p.f((Object) components, "components");
        d7.k$a item = d7.k$a.a;
        m6.g item2 = m6.h.c((Object) null);
        d7.g item3 = new d7.g(components, (d7.k) item, item2);
        this.a = item3;
        H7.n item4 = item3.e();
        H7.a item5 = item4.c();
        this.b = item5;
    }

    public static final d7.g d(d7.f item) {
        return item.a;
    }

    public void a(q7.c fqName, java.util.Collection packageFragments) {
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        kotlin.jvm.internal.p.f((Object) packageFragments, "packageFragments");
        e7.h item = this.e(fqName);
        S7.a.a(packageFragments, (Object) item);
    }

    public java.util.List b(q7.c fqName) {
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        e7.h item = this.e(fqName);
        return n6.q.q((Object) item);
    }

    public boolean c(q7.c fqName) {
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        d7.g item = this.a;
        d7.b item2 = item.a();
        a7.p item3 = item2.d();
        h7.u item4 = a7.o.a(item3, fqName, false, 2, (Object) null);
        if (item4 != null) {
            return false;
        }
        return true;
    }

    public final e7.h e(q7.c item) {
        d7.g item2 = this.a;
        d7.b item3 = item2.a();
        a7.p item4 = item3.d();
        h7.u item5 = a7.o.a(item4, item, false, 2, (Object) null);
        if (item5 != null) {
            H7.a item6 = this.b;
            d7.f$a item7 = new d7.f$a(this, item5);
            Object object = item6.a((Object) item, (B6.a) item7);
            return (e7.h) object;
        }
        return null;
    }

    public java.util.List f(q7.c fqName, kotlin.jvm.functions.Function1 nameFilter) {
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        kotlin.jvm.internal.p.f((Object) nameFilter, "nameFilter");
        e7.h item = this.e(fqName);
        if (item == null) {
            if (0 != 0) {
                return null;
            }
            return n6.q.m();
        }
        java.util.List list = item.M0();
        if (list != null) {
            return list;
        }
        return n6.q.m();
    }

    public java.util.Collection q(q7.c item, kotlin.jvm.functions.Function1 function1) {
        java.util.List list = this.f(item, function1);
        return list;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LazyJavaPackageFragmentProvider of module ");
        d7.g item = this.a;
        d7.b item2 = item.a();
        R6.H item3 = item2.m();
        stringBuilder.append((Object) item3);
        return stringBuilder.toString();
    }
}
