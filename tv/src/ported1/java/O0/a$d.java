package O0;

/** FilteringConfigProvider.kt */
public final class a$d extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.management.filtering.a$c$f e;

    public a$d(com.adguard.android.management.filtering.a$c$f item) {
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
        boolean flag = item2.b();
        String text = String.valueOf(flag);
        String[] array = new String[] {"Hide IP address", text};
        return n6.q.p((Object[]) array);
    }
}
