package H0;

/** PlusManagerNotificationAssistantImpl.kt */
public final class h$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final android.content.Intent e;

    public h$h(android.content.Intent intent) {
        super(2);
        this.e = intent;
    }

    public final void a(K3.b item, android.content.Context it) {
        kotlin.jvm.internal.p.f((Object) item, "$this$onClick");
        kotlin.jvm.internal.p.f((Object) it, "it");
        android.content.Intent intent = this.e;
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
