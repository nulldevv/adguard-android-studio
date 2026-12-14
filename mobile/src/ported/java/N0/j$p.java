package N0;

/** PlusManagerNotificationAssistantImpl.kt */
public final class j$p extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final N0.j$p e;

    static {
        N0.j$p item = new N0.j$p();
        e = item;
    }

    public j$p() {
        super(2);
    }

    public final void a(j1.c item, com.adguard.android.storage.PromoNotification it) {
        kotlin.jvm.internal.p.g((Object) item, "$this$showNotificationAndSave");
        kotlin.jvm.internal.p.g((Object) it, "it");
        item.S(it);
    }

    public Object invoke(Object object, Object object2) {
        j1.c item = (j1.c) object;
        com.adguard.android.storage.PromoNotification promoNotification = (com.adguard.android.storage.PromoNotification) object2;
        this.a(item, promoNotification);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
