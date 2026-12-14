package w8;

/** AbstractDeserializedPackageFragmentProvider.kt */
public abstract class a implements J7.P {
    public final z8.n a;
    public final w8.v b;
    public final J7.H c;
    public w8.k d;
    public final z8.h e;

    public a(z8.n storageManager, w8.v finder, J7.H moduleDescriptor) {
        kotlin.jvm.internal.p.g((Object) storageManager, "storageManager");
        kotlin.jvm.internal.p.g((Object) finder, "finder");
        kotlin.jvm.internal.p.g((Object) moduleDescriptor, "moduleDescriptor");
        this.a = storageManager;
        this.b = finder;
        this.c = moduleDescriptor;
        w8.a$a item = new w8.a$a(this);
        z8.h item2 = storageManager.i((kotlin.jvm.functions.Function1) item);
        this.e = item2;
    }

    public java.util.List a(i8.c fqName) {
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        z8.h item = this.e;
        Object object = ((kotlin.jvm.functions.Function1) item).invoke((Object) fqName);
        return f7.q.q(object);
    }

    public void b(i8.c fqName, java.util.Collection packageFragments) {
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        kotlin.jvm.internal.p.g((Object) packageFragments, "packageFragments");
        z8.h item = this.e;
        Object object = ((kotlin.jvm.functions.Function1) item).invoke((Object) fqName);
        K8.a.a(packageFragments, object);
    }

    public boolean c(i8.c fqName) {
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        z8.h item = this.e;
        boolean flag = item.n((Object) fqName);
        if (!flag) {
            w8.o item2 = this.d(fqName);
            if (item2 != null) {
                return false;
            }
            return true;
        }
        z8.h item3 = this.e;
        Object object = ((kotlin.jvm.functions.Function1) item3).invoke((Object) fqName);
        J7.L item4 = (J7.L) object;
        if (item4 != null) {
            return false;
        }
        return true;
    }

    public abstract w8.o d(i8.c item);

    public final w8.k e() {
        w8.k item = this.d;
        if (item == null) {
            kotlin.jvm.internal.p.x("components");
            return null;
        }
        return item;
    }

    public final w8.v f() {
        return this.b;
    }

    public final J7.H g() {
        return this.c;
    }

    public final z8.n h() {
        return this.a;
    }

    public final void i(w8.k item) {
        kotlin.jvm.internal.p.g((Object) item, "<set-?>");
        this.d = item;
    }

    public java.util.Collection l(i8.c fqName, kotlin.jvm.functions.Function1 nameFilter) {
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        kotlin.jvm.internal.p.g((Object) nameFilter, "nameFilter");
        java.util.Set set = f7.V.d();
        return set;
    }
}
