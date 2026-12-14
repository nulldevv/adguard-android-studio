package S2;

/** HttpsFilteredWebsitesViewModel.kt */
public final class c$a {
    public final java.util.List a;
    public final boolean b;
    public final boolean c;
    public final X4.a d;

    public c$a(java.util.List rows, boolean flag, boolean flag2, X4.a colorStrategy) {
        kotlin.jvm.internal.p.g((Object) rows, "rows");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.a = rows;
        this.b = flag;
        this.c = flag2;
        this.d = colorStrategy;
    }

    public final X4.a a() {
        return this.d;
    }

    public final boolean b() {
        return this.c;
    }

    public final boolean c() {
        return this.b;
    }

    public final java.util.List d() {
        return this.a;
    }
}
