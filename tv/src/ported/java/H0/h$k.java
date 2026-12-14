package H0;

/** PlusManagerNotificationAssistantImpl.kt */
public final class h$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final H0.h e;
    public final o1.r i;

    public h$k(H0.h item, o1.r item2) {
        super(2);
        this.e = item;
        this.i = item2;
    }

    public final void a(J3.a item, android.content.Context context) {
        kotlin.jvm.internal.p.f((Object) item, "$this$showNotificationAndSave");
        kotlin.jvm.internal.p.f((Object) context, "context");
        H0.h item2 = this.e;
        o1.r item3 = this.i;
        H0.h.j(item2, item, item3, context);
    }

    public Object invoke(Object object, Object object2) {
        J3.a item = (J3.a) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
