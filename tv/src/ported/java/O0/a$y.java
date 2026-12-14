package O0;

/** FilteringConfigProvider.kt */
public final class a$y extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.management.filtering.a$c$f e;

    public a$y(com.adguard.android.management.filtering.a$c$f item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        com.adguard.android.management.filtering.a$c$f item = this.e;
        if (item == null) {
            String text = String.valueOf(false);
            String[] array = new String[] {"Stealth mode enabled", text};
            return n6.q.p((Object[]) array);
        }
        String text2 = String.valueOf(true);
        String[] array2 = new String[] {"Stealth mode enabled", text2};
        return n6.q.p((Object[]) array2);
    }
}
