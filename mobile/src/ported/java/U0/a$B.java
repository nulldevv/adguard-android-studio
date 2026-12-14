package U0;

/** FilteringConfigProvider.kt */
public final class a$B extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.management.filtering.a$c$f e;

    public a$B(com.adguard.android.management.filtering.a$c$f item) {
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
        boolean flag = item2.a();
        String text = String.valueOf(flag);
        String[] array = new String[] {"Self destructing third-party cookies", text};
        return f7.q.p((Object[]) array);
    }
}
