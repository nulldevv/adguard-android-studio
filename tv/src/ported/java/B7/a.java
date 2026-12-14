package B7;

/** AbstractScopeAdapter.kt */
public abstract class a implements B7.h {
    public a() {}

    public java.util.Collection a(q7.f name, Z6.b location) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) location, "location");
        B7.h item = this.i();
        return item.a(name, location);
    }

    public java.util.Set b() {
        B7.h item = this.i();
        return item.b();
    }

    public java.util.Collection c(q7.f name, Z6.b location) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) location, "location");
        B7.h item = this.i();
        return item.c(name, location);
    }

    public java.util.Set d() {
        B7.h item = this.i();
        return item.d();
    }

    public R6.h e(q7.f name, Z6.b location) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) location, "location");
        B7.h item = this.i();
        return ((B7.k) item).e(name, location);
    }

    public java.util.Set f() {
        B7.h item = this.i();
        return item.f();
    }

    public java.util.Collection g(B7.d kindFilter, kotlin.jvm.functions.Function1 nameFilter) {
        kotlin.jvm.internal.p.f((Object) kindFilter, "kindFilter");
        kotlin.jvm.internal.p.f((Object) nameFilter, "nameFilter");
        B7.h item = this.i();
        return ((B7.k) item).g(kindFilter, nameFilter);
    }

    public final B7.h h() {
        B7.h item = this.i();
        boolean flag = item instanceof B7.a;
        if (!flag) {
            return this.i();
        }
        B7.h item2 = this.i();
        kotlin.jvm.internal.p.d((Object) item2, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter");
        B7.a item3 = (B7.a) item2;
        B7.h item4 = item3.h();
        return item4;
    }

    public abstract B7.h i();
}
