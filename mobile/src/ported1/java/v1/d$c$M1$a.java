package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$M1$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final v1.d$c$M1$a e;

    static {
        v1.d$c$M1$a item = new v1.d$c$M1$a();
        e = item;
    }

    public d$c$M1$a() {
        super(1);
    }

    public final f3.d a(f3.e configuration) {
        kotlin.jvm.internal.p.g((Object) configuration, "configuration");
        f3.d$a item = f3.d.j;
        return item.a(configuration);
    }

    public Object invoke(Object object) {
        f3.e item = (f3.e) object;
        f3.d item2 = this.a(item);
        return item2;
    }
}
