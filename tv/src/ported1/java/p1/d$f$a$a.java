package p1;

/** FilteringLogStorageImpl.kt */
public final class d$f$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final p1.d$f$a$a e;

    static {
        p1.d$f$a$a item = new p1.d$f$a$a();
        e = item;
    }

    public d$f$a$a() {
        super(1);
    }

    public final E.g a(f3.a itemView) {
        kotlin.jvm.internal.p.f((Object) itemView, "itemView");
        E.g$a item = E.g.Companion;
        String text = itemView.e();
        return item.a(text);
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        E.g item2 = this.a(item);
        return item2;
    }
}
