package U0;

/** FilteringConfigProvider.kt */
public final class a$e extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.management.filtering.a$c$f e;

    public a$e(com.adguard.android.management.filtering.a$c$f item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        com.adguard.android.management.filtering.a$c$f item = this.e;
        com.adguard.android.management.filtering.a$c$a item2 = item.d();
        String text = item2.a();
        String[] array = new String[] {"Custom IP address", text};
        return f7.q.p((Object[]) array);
    }
}
