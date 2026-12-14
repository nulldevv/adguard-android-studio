package A1;

/** FilteringLogStorageImpl.kt */
public final class d$e$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final A1.d$e$a$a e;

    static {
        A1.d$e$a$a item = new A1.d$e$a$a();
        e = item;
    }

    public d$e$a$a() {
        super(1);
    }

    public final G.e a(c4.a itemView) {
        kotlin.jvm.internal.p.g((Object) itemView, "itemView");
        G.e$a item = G.e.Companion;
        String text = itemView.e();
        return item.a(text);
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        G.e item2 = this.a(item);
        return item2;
    }
}
