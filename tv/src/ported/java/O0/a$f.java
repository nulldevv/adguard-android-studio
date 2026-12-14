package O0;

/** FilteringConfigProvider.kt */
public final class a$f extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.management.filtering.a$c$f e;

    public a$f(com.adguard.android.management.filtering.a$c$f item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        com.adguard.android.management.filtering.a$c$f item = this.e;
        com.adguard.android.management.filtering.a$c$b item2 = item.e();
        boolean flag = item2.b();
        String text = String.valueOf(flag);
        String[] array = new String[] {"Hide Referer from third-parties", text};
        return n6.q.p((Object[]) array);
    }
}
