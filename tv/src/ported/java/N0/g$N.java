package N0;

/** ProtectionManager.kt */
public final class g$N extends kotlin.jvm.internal.r implements B6.a {
    public final H.g$c e;

    public g$N(H.g$c item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        H.g$c item = this.e;
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = item.g();
        String text = String.valueOf((Object) httpsFilteringMode);
        String[] array = new String[] {"HTTPS filtering mode", text};
        return n6.q.p((Object[]) array);
    }
}
