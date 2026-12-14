package V2;

/** RecentActivityViewModel.kt */
public final class l$m$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final V2.l$m$a e;

    static {
        V2.l$m$a item = new V2.l$m$a();
        e = item;
    }

    public l$m$a() {
        super(1);
    }

    public final V2.l$g a(V2.l$g configuration) {
        kotlin.jvm.internal.p.g((Object) configuration, "configuration");
        V2.l$h$c item = new V2.l$h$c(0);
        return V2.l$g.b(configuration, (java.util.List) null, (V2.l$h) item, false, 5, (Object) null);
    }

    public Object invoke(Object object) {
        V2.l$g item = (V2.l$g) object;
        V2.l$g item2 = this.a(item);
        return item2;
    }
}
