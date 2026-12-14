package o2;

/** GeneralSettingsCatalog.kt */
public final class z$k$a$a extends kotlin.jvm.internal.r implements t7.a {
    public final o2.z0 e;
    public final com.adguard.android.storage.Theme i;
    public final boolean j;
    public final o2.z k;
    public final android.view.View l;

    public z$k$a$a(o2.z0 item, com.adguard.android.storage.Theme theme, boolean flag, o2.z item2, android.view.View view) {
        super(0);
        this.e = item;
        this.i = theme;
        this.j = flag;
        this.k = item2;
        this.l = view;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        o2.v item = o2.v.a;
        o2.z0 item2 = this.e;
        com.adguard.android.storage.Theme theme = this.i;
        boolean flag = this.j;
        o2.z item3 = this.k;
        m3.e item4 = o2.z.c(item3);
        android.view.View view = this.l;
        o2.z item5 = this.k;
        o2.z$k$a$a$a item6 = new o2.z$k$a$a$a(item5);
        item.h(item2, theme, flag, item4, view, (kotlin.jvm.functions.Function1) item6);
    }
}
