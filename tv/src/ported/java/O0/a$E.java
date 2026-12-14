package O0;

/** FilteringConfigProvider.kt */
public final class a$E extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.management.filtering.a$c$f e;

    public a$E(com.adguard.android.management.filtering.a$c$f item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        com.adguard.android.management.filtering.a$c$f item = this.e;
        com.adguard.android.management.filtering.a$c$c item2 = item.f();
        String text = item2.a();
        String[] array = new String[] {"Custom User-Agent", text};
        return n6.q.p((Object[]) array);
    }
}
