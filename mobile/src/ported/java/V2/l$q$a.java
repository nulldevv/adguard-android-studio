package V2;

/** RecentActivityViewModel.kt */
public final class l$q$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final V2.l$h$d e;

    public l$q$a(V2.l$h$d item) {
        super(1);
        this.e = item;
    }

    public final V2.l$g a(V2.l$g configuration) {
        kotlin.jvm.internal.p.g((Object) configuration, "configuration");
        V2.l$h$d item = this.e;
        return V2.l$g.b(configuration, (java.util.List) null, (V2.l$h) item, false, 5, (Object) null);
    }

    public Object invoke(Object object) {
        V2.l$g item = (V2.l$g) object;
        V2.l$g item2 = this.a(item);
        return item2;
    }
}
