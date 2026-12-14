package B0;

/** PrivateDnsConflictNotificationPresenter.kt */
public final class d$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final B0.d$a$a e;

    static {
        B0.d$a$a item = new B0.d$a$a();
        e = item;
    }

    public d$a$a() {
        super(2);
    }

    public final void a(K3.b item, android.content.Context it) {
        kotlin.jvm.internal.p.f((Object) item, "$this$onClick");
        kotlin.jvm.internal.p.f((Object) it, "it");
        c4.f item2 = c4.f.a;
        android.content.Intent intent = item2.d();
        item.h(intent);
        item.g(0x8000000);
    }

    public Object invoke(Object object, Object object2) {
        K3.b item = (K3.b) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
