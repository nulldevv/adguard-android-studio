package A1;

/** FilteringLogStorageImpl.kt */
public final class d$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final A1.d$a$a$a e;

    static {
        A1.d$a$a$a item = new A1.d$a$a$a();
        e = item;
    }

    public d$a$a$a() {
        super(1);
    }

    public final String a(c4.a itemView) {
        kotlin.jvm.internal.p.g((Object) itemView, "itemView");
        return itemView.e();
    }

    public Object invoke(Object object) {
        c4.a item = (c4.a) object;
        String text = this.a(item);
        return text;
    }
}
