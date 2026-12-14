package N0;

/** PlusManagerNotificationAssistantImpl.kt */
public final class j$m extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final N0.j e;

    public j$m(N0.j item) {
        super(2);
        this.e = item;
    }

    public final void a(J4.a item, android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) item, "$this$showNotificationAndSave");
        kotlin.jvm.internal.p.g((Object) context, "context");
        N0.j item2 = this.e;
        N0.j.g(item2, item, context);
    }

    public Object invoke(Object object, Object object2) {
        J4.a item = (J4.a) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
