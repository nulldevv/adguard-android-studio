package U0;

/** FilteringConfigProvider.kt */
public final class a$C extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.management.filtering.a$c$f e;

    public a$C(com.adguard.android.management.filtering.a$c$f item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        com.adguard.android.management.filtering.a$c$f item = this.e;
        com.adguard.android.management.filtering.a$c$g item2 = item.o();
        int value = item2.b();
        String text = String.valueOf(value);
        String[] array = new String[] {"Third-party cookies TTL", text};
        return f7.q.p((Object[]) array);
    }
}
