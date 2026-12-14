package N0;

/** PlusManagerNotificationAssistantImpl.kt */
public final class j$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final N0.j e;
    public final z1.r i;

    public j$k(N0.j item, z1.r item2) {
        super(2);
        this.e = item;
        this.i = item2;
    }

    public final void a(J4.a item, android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) item, "$this$showNotificationAndSave");
        kotlin.jvm.internal.p.g((Object) context, "context");
        N0.j item2 = this.e;
        z1.r item3 = this.i;
        N0.j.j(item2, item, item3, context);
    }

    public Object invoke(Object object, Object object2) {
        J4.a item = (J4.a) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
