package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$M1$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final m1.d$c$M1$a e;

    static {
        m1.d$c$M1$a item = new m1.d$c$M1$a();
        e = item;
    }

    public d$c$M1$a() {
        super(1);
    }

    public final k2.d a(k2.e configuration) {
        kotlin.jvm.internal.p.f((Object) configuration, "configuration");
        k2.d$a item = k2.d.j;
        return item.a(configuration);
    }

    public Object invoke(Object object) {
        k2.e item = (k2.e) object;
        k2.d item2 = this.a(item);
        return item2;
    }
}
