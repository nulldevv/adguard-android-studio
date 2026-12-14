package I2;

/** ProxyServerViewModel.kt */
public final class V$a {
    public final boolean a;
    public final java.util.List b;
    public final I0.c c;
    public final X4.a d;

    public V$a(boolean flag, java.util.List proxies, I0.c item, X4.a colorStrategy) {
        kotlin.jvm.internal.p.g((Object) proxies, "proxies");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.a = flag;
        this.b = proxies;
        this.c = item;
        this.d = colorStrategy;
    }

    public final X4.a a() {
        return this.d;
    }

    public final boolean b() {
        return this.a;
    }

    public final java.util.List c() {
        return this.b;
    }

    public final I0.c d() {
        return this.c;
    }
}
