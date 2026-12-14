package G0;

/** PrivateDnsConflictNotificationPresenter.kt */
public final class d$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final G0.d$a$a e;

    static {
        G0.d$a$a item = new G0.d$a$a();
        e = item;
    }

    public d$a$a() {
        super(2);
    }

    public final void a(K4.b item, android.content.Context it) {
        kotlin.jvm.internal.p.g((Object) item, "$this$onClick");
        kotlin.jvm.internal.p.g((Object) it, "it");
        g5.k item2 = g5.k.a;
        android.content.Intent intent = item2.e();
        item.h(intent);
        item.g(0x8000000);
    }

    public Object invoke(Object object, Object object2) {
        K4.b item = (K4.b) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
