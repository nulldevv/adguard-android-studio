package o2;

/** GeneralSettingActions.kt */
public final class v$c$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final o2.v$c$a$a e;

    static {
        o2.v$c$a$a item = new o2.v$c$a$a();
        e = item;
    }

    public v$c$a$a() {
        super(2);
    }

    public final Integer a(com.adguard.android.storage.Theme theme, com.adguard.android.storage.Theme theme2) {
        o2.v item = o2.v.a;
        kotlin.jvm.internal.p.d((Object) theme);
        int value = o2.v.a(item, theme);
        kotlin.jvm.internal.p.d((Object) theme2);
        int value2 = o2.v.a(item, theme2);
        int value3 = kotlin.jvm.internal.p.i(value, value2);
        return Integer.valueOf(value3);
    }

    public Object invoke(Object object, Object object2) {
        com.adguard.android.storage.Theme theme = (com.adguard.android.storage.Theme) object;
        com.adguard.android.storage.Theme theme2 = (com.adguard.android.storage.Theme) object2;
        Integer integer = this.a(theme, theme2);
        return integer;
    }
}
