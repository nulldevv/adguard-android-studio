package H0;

/** PlusManagerNotificationAssistantImpl.kt */
public final class h$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final H0.h e;

    public h$m(H0.h item) {
        super(2);
        this.e = item;
    }

    public final void a(J3.a item, android.content.Context context) {
        kotlin.jvm.internal.p.f((Object) item, "$this$showNotificationAndSave");
        kotlin.jvm.internal.p.f((Object) context, "context");
        H0.h item2 = this.e;
        H0.h.g(item2, item, context);
    }

    public Object invoke(Object object, Object object2) {
        J3.a item = (J3.a) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
