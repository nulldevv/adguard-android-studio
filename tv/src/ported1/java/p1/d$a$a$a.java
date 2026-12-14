package p1;

/** FilteringLogStorageImpl.kt */
public final class d$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final p1.d$a$a$a e;

    static {
        p1.d$a$a$a item = new p1.d$a$a$a();
        e = item;
    }

    public d$a$a$a() {
        super(1);
    }

    public final String a(f3.a itemView) {
        kotlin.jvm.internal.p.f((Object) itemView, "itemView");
        return itemView.e();
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        String text = this.a(item);
        return text;
    }
}
