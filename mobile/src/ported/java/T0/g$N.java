package T0;

/** ProtectionManager.kt */
public final class g$N extends kotlin.jvm.internal.r implements t7.a {
    public final J.i$e e;

    public g$N(J.i$e item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        J.i$e item = this.e;
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = item.g();
        String text = String.valueOf((Object) httpsFilteringMode);
        String[] array = new String[] {"HTTPS filtering mode", text};
        return f7.q.p((Object[]) array);
    }
}
