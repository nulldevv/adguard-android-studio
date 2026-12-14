package p1;

/** FilteringLogStorageImpl.kt */
public final class d$e$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final p1.d$e$a$a e;

    static {
        p1.d$e$a$a item = new p1.d$e$a$a();
        e = item;
    }

    public d$e$a$a() {
        super(1);
    }

    public final E.f a(f3.a itemView) {
        kotlin.jvm.internal.p.f((Object) itemView, "itemView");
        E.f$a item = E.f.Companion;
        String text = itemView.e();
        return item.a(text);
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        E.f item2 = this.a(item);
        return item2;
    }
}
