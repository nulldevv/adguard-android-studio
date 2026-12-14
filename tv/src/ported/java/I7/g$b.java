package I7;

/** AbstractTypeConstructor.kt */
public final class g$b {
    public final java.util.Collection a;
    public java.util.List b;

    public g$b(java.util.Collection allSupertypes) {
        kotlin.jvm.internal.p.f((Object) allSupertypes, "allSupertypes");
        this.a = allSupertypes;
        K7.k item = K7.k.a;
        I7.G item2 = item.l();
        java.util.List list = n6.q.e((Object) item2);
        this.b = list;
    }

    public final java.util.Collection a() {
        return this.a;
    }

    public final java.util.List b() {
        return this.b;
    }

    public final void c(java.util.List list) {
        kotlin.jvm.internal.p.f((Object) list, "<set-?>");
        this.b = list;
    }
}
