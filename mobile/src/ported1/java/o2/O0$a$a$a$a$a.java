package o2;

/** UpdatesSettingsCatalog.kt */
public final class O0$a$a$a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final o2.O0$a$a$a$a$a e;

    static {
        o2.O0$a$a$a$a$a item = new o2.O0$a$a$a$a$a();
        e = item;
    }

    public O0$a$a$a$a$a() {
        super(2);
    }

    public final void a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI view, com.adguard.android.storage.AutoUpdatePeriod autoUpdatePeriod) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) autoUpdatePeriod, "autoUpdatePeriod");
        int value = o2.P0.a(autoUpdatePeriod);
        view.setMiddleTitle(value);
        view.setCompoundButtonTalkback(value);
    }

    public Object invoke(Object object, Object object2) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) object;
        com.adguard.android.storage.AutoUpdatePeriod autoUpdatePeriod = (com.adguard.android.storage.AutoUpdatePeriod) object2;
        this.a(constructRTI, autoUpdatePeriod);
        e7.E item = e7.E.a;
        return item;
    }
}
