package p1;

/** FilteringLogStorageImpl.kt */
public final class d$d$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final p1.d$d$a$a e;

    static {
        p1.d$d$a$a item = new p1.d$d$a$a();
        e = item;
    }

    public d$d$a$a() {
        super(1);
    }

    public final E.e a(f3.a itemView) {
        kotlin.jvm.internal.p.f((Object) itemView, "itemView");
        E.e$a item = E.e.Companion;
        String text = itemView.e();
        return item.a(text);
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        E.e item2 = this.a(item);
        return item2;
    }
}
