package H0;

/** PlusManagerNotificationAssistantImpl.kt */
public final class h$o extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final H0.h e;
    public final com.adguard.android.storage.PromoNotification i;
    public final F0.a j;

    public h$o(H0.h item, com.adguard.android.storage.PromoNotification promoNotification, F0.a item2) {
        super(2);
        this.e = item;
        this.i = promoNotification;
        this.j = item2;
    }

    public final void a(J3.a item, android.content.Context context) {
        kotlin.jvm.internal.p.f((Object) item, "$this$showNotificationAndSave");
        kotlin.jvm.internal.p.f((Object) context, "context");
        H0.h item2 = this.e;
        com.adguard.android.storage.PromoNotification promoNotification = this.i;
        F0.a item3 = this.j;
        H0.h.i(item2, item, promoNotification, item3, context);
    }

    public Object invoke(Object object, Object object2) {
        J3.a item = (J3.a) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
