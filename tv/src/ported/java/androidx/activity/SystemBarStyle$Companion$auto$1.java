package androidx.activity;

/** EdgeToEdge.kt */
final class SystemBarStyle$Companion$auto$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.activity.SystemBarStyle$Companion$auto$1 INSTANCE;

    static {
        androidx.activity.SystemBarStyle$Companion$auto$1 item = new androidx.activity.SystemBarStyle$Companion$auto$1();
        INSTANCE = item;
    }

    public SystemBarStyle$Companion$auto$1() {
        super(1);
    }

    public final Boolean invoke(android.content.res.Resources resources) {
        kotlin.jvm.internal.p.f((Object) resources, "resources");
        android.content.res.Configuration configuration = resources.getConfiguration();
        int value = configuration.uiMode;
        int value2 = (value & 48);
        if (value2 != 32) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        android.content.res.Resources resources = (android.content.res.Resources) object;
        Boolean item = this.invoke(resources);
        return item;
    }
}
