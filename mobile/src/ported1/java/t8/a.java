package t8;

/** AbstractScopeAdapter.kt */
public abstract class a implements t8.h {
    public a() {}

    public java.util.Collection a(i8.f name, R7.b location) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) location, "location");
        t8.h item = this.i();
        return item.a(name, location);
    }

    public java.util.Set b() {
        t8.h item = this.i();
        return item.b();
    }

    public java.util.Collection c(i8.f name, R7.b location) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) location, "location");
        t8.h item = this.i();
        return item.c(name, location);
    }

    public java.util.Set d() {
        t8.h item = this.i();
        return item.d();
    }

    public J7.h e(i8.f name, R7.b location) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) location, "location");
        t8.h item = this.i();
        return ((t8.k) item).e(name, location);
    }

    public java.util.Set f() {
        t8.h item = this.i();
        return item.f();
    }

    public java.util.Collection g(t8.d kindFilter, kotlin.jvm.functions.Function1 nameFilter) {
        kotlin.jvm.internal.p.g((Object) kindFilter, "kindFilter");
        kotlin.jvm.internal.p.g((Object) nameFilter, "nameFilter");
        t8.h item = this.i();
        return ((t8.k) item).g(kindFilter, nameFilter);
    }

    public final t8.h h() {
        t8.h item = this.i();
        boolean flag = item instanceof t8.a;
        if (!flag) {
            return this.i();
        }
        t8.h item2 = this.i();
        kotlin.jvm.internal.p.e((Object) item2, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter");
        t8.a item3 = (t8.a) item2;
        t8.h item4 = item3.h();
        return item4;
    }

    public abstract t8.h i();
}
