package N0;

/** PlusManagerNotificationAssistantImpl.kt */
public final class j$o extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final N0.j e;
    public final com.adguard.android.storage.PromoNotification i;
    public final L0.a j;

    public j$o(N0.j item, com.adguard.android.storage.PromoNotification promoNotification, L0.a item2) {
        super(2);
        this.e = item;
        this.i = promoNotification;
        this.j = item2;
    }

    public final void a(J4.a item, android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) item, "$this$showNotificationAndSave");
        kotlin.jvm.internal.p.g((Object) context, "context");
        N0.j item2 = this.e;
        com.adguard.android.storage.PromoNotification promoNotification = this.i;
        L0.a item3 = this.j;
        N0.j.i(item2, item, promoNotification, item3, context);
    }

    public Object invoke(Object object, Object object2) {
        J4.a item = (J4.a) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
