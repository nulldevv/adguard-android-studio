package E2;

/** PerAppLanguageManager.kt */
public final class b extends F5.h {
    public final android.content.Context f;
    public final java.util.Set g;

    public b(android.content.Context context, D1.a configurations) {
        super(context);
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) configurations, "configurations");
        this.f = context;
        java.util.Map map = configurations.q();
        java.util.Set set = map.keySet();
        this.g = set;
    }

    public java.util.Set c() {
        return this.g;
    }

    public final boolean g() {
        android.content.Context context = this.f;
        androidx.core.os.LocaleListCompat localeListCompat = androidx.core.app.LocaleManagerCompat.getApplicationLocales(context);
        boolean flag = localeListCompat.isEmpty();
        return (flag ^ true);
    }
}
