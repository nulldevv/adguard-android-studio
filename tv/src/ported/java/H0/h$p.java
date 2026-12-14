package H0;

/** PlusManagerNotificationAssistantImpl.kt */
public final class h$p extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final H0.h$p e;

    static {
        H0.h$p item = new H0.h$p();
        e = item;
    }

    public h$p() {
        super(2);
    }

    public final void a(d1.c item, com.adguard.android.storage.PromoNotification it) {
        kotlin.jvm.internal.p.f((Object) item, "$this$showNotificationAndSave");
        kotlin.jvm.internal.p.f((Object) it, "it");
        item.o(it);
    }

    public Object invoke(Object object, Object object2) {
        d1.c item = (d1.c) object;
        com.adguard.android.storage.PromoNotification promoNotification = (com.adguard.android.storage.PromoNotification) object2;
        this.a(item, promoNotification);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
