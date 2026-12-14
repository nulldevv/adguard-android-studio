package O0;

/** FilteringConfigProvider.kt */
public final class a$l extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.management.filtering.a$c$f e;

    public a$l(com.adguard.android.management.filtering.a$c$f item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        com.adguard.android.management.filtering.a$c$f item = this.e;
        boolean flag = item.g();
        String text = String.valueOf(flag);
        String[] array = new String[] {"Disable cache for third-party requests", text};
        return n6.q.p((Object[]) array);
    }
}
