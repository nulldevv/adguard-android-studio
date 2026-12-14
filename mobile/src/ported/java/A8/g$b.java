package A8;

/** AbstractTypeConstructor.kt */
public final class g$b {
    public final java.util.Collection a;
    public java.util.List b;

    public g$b(java.util.Collection allSupertypes) {
        kotlin.jvm.internal.p.g((Object) allSupertypes, "allSupertypes");
        this.a = allSupertypes;
        C8.k item = C8.k.a;
        A8.G item2 = item.l();
        java.util.List list = f7.q.e((Object) item2);
        this.b = list;
    }

    public final java.util.Collection a() {
        return this.a;
    }

    public final java.util.List b() {
        return this.b;
    }

    public final void c(java.util.List list) {
        kotlin.jvm.internal.p.g((Object) list, "<set-?>");
        this.b = list;
    }
}
