package E7;

/** AbstractDeserializedPackageFragmentProvider.kt */
public abstract class a implements R6.P {
    public final H7.n a;
    public final E7.v b;
    public final R6.H c;
    public E7.k d;
    public final H7.h e;

    public a(H7.n storageManager, E7.v finder, R6.H moduleDescriptor) {
        kotlin.jvm.internal.p.f((Object) storageManager, "storageManager");
        kotlin.jvm.internal.p.f((Object) finder, "finder");
        kotlin.jvm.internal.p.f((Object) moduleDescriptor, "moduleDescriptor");
        this.a = storageManager;
        this.b = finder;
        this.c = moduleDescriptor;
        E7.a$a item = new E7.a$a(this);
        H7.h item2 = storageManager.i((kotlin.jvm.functions.Function1) item);
        this.e = item2;
    }

    public void a(q7.c fqName, java.util.Collection packageFragments) {
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        kotlin.jvm.internal.p.f((Object) packageFragments, "packageFragments");
        H7.h item = this.e;
        Object object = ((kotlin.jvm.functions.Function1) item).invoke((Object) fqName);
        S7.a.a(packageFragments, object);
    }

    public java.util.List b(q7.c fqName) {
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        H7.h item = this.e;
        Object object = ((kotlin.jvm.functions.Function1) item).invoke((Object) fqName);
        return n6.q.q(object);
    }

    public boolean c(q7.c fqName) {
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        H7.h item = this.e;
        boolean flag = item.m((Object) fqName);
        if (!flag) {
            E7.o item2 = this.d(fqName);
            if (item2 != null) {
                return false;
            }
            return true;
        }
        H7.h item3 = this.e;
        Object object = ((kotlin.jvm.functions.Function1) item3).invoke((Object) fqName);
        R6.L item4 = (R6.L) object;
        if (item4 != null) {
            return false;
        }
        return true;
    }

    public abstract E7.o d(q7.c item);

    public final E7.k e() {
        E7.k item = this.d;
        if (item == null) {
            kotlin.jvm.internal.p.w("components");
            return null;
        }
        return item;
    }

    public final E7.v f() {
        return this.b;
    }

    public final R6.H g() {
        return this.c;
    }

    public final H7.n h() {
        return this.a;
    }

    public final void i(E7.k item) {
        kotlin.jvm.internal.p.f((Object) item, "<set-?>");
        this.d = item;
    }

    public java.util.Collection q(q7.c fqName, kotlin.jvm.functions.Function1 nameFilter) {
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        kotlin.jvm.internal.p.f((Object) nameFilter, "nameFilter");
        java.util.Set set = n6.V.d();
        return set;
    }
}
