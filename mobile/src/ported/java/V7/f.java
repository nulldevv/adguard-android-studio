package V7;

/** LazyJavaPackageFragmentProvider.kt */
public final class f implements J7.P {
    public final V7.g a;
    public final z8.a b;

    public f(V7.b components) {
        kotlin.jvm.internal.p.g((Object) components, "components");
        V7.k$a item = V7.k$a.a;
        e7.g item2 = e7.h.c((Object) null);
        V7.g item3 = new V7.g(components, (V7.k) item, item2);
        this.a = item3;
        z8.n item4 = item3.e();
        z8.a item5 = item4.d();
        this.b = item5;
    }

    public static final V7.g d(V7.f item) {
        return item.a;
    }

    public java.util.List a(i8.c fqName) {
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        W7.h item = this.e(fqName);
        return f7.q.q((Object) item);
    }

    public void b(i8.c fqName, java.util.Collection packageFragments) {
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        kotlin.jvm.internal.p.g((Object) packageFragments, "packageFragments");
        W7.h item = this.e(fqName);
        K8.a.a(packageFragments, (Object) item);
    }

    public boolean c(i8.c fqName) {
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        V7.g item = this.a;
        V7.b item2 = item.a();
        S7.p item3 = item2.d();
        Z7.u item4 = S7.o.a(item3, fqName, false, 2, (Object) null);
        if (item4 != null) {
            return false;
        }
        return true;
    }

    public final W7.h e(i8.c item) {
        V7.g item2 = this.a;
        V7.b item3 = item2.a();
        S7.p item4 = item3.d();
        Z7.u item5 = S7.o.a(item4, item, false, 2, (Object) null);
        if (item5 != null) {
            z8.a item6 = this.b;
            V7.f$a item7 = new V7.f$a(this, item5);
            Object object = item6.a((Object) item, (t7.a) item7);
            return (W7.h) object;
        }
        return null;
    }

    public java.util.List f(i8.c fqName, kotlin.jvm.functions.Function1 nameFilter) {
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        kotlin.jvm.internal.p.g((Object) nameFilter, "nameFilter");
        W7.h item = this.e(fqName);
        if (item == null) {
            if (0 != 0) {
                return null;
            }
            return f7.q.m();
        }
        java.util.List list = item.M0();
        if (list != null) {
            return list;
        }
        return f7.q.m();
    }

    public java.util.Collection l(i8.c item, kotlin.jvm.functions.Function1 function1) {
        java.util.List list = this.f(item, function1);
        return list;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LazyJavaPackageFragmentProvider of module ");
        V7.g item = this.a;
        V7.b item2 = item.a();
        J7.H item3 = item2.m();
        stringBuilder.append((Object) item3);
        return stringBuilder.toString();
    }
}
