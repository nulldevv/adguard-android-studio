package o2;

/** GeneralSettingActions.kt */
public final class v$c$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final kotlin.jvm.internal.G e;

    public v$c$a$c(kotlin.jvm.internal.G item) {
        super(2);
        this.e = item;
    }

    public final void a(com.adguard.android.storage.Theme theme, y4.b dialog) {
        kotlin.jvm.internal.p.g((Object) theme, "theme");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.G item = this.e;
        item.e = theme;
        ((y4.d) dialog).dismiss();
    }

    public Object invoke(Object object, Object object2) {
        com.adguard.android.storage.Theme theme = (com.adguard.android.storage.Theme) object;
        y4.b item = (y4.b) object2;
        this.a(theme, item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
