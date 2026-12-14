package U0;

/** FilteringConfigProvider.kt */
public final class a$t extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.management.filtering.a$c$f e;

    public a$t(com.adguard.android.management.filtering.a$c$f item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        com.adguard.android.management.filtering.a$c$f item = this.e;
        com.adguard.android.management.filtering.a$c$e item2 = item.k();
        boolean flag = item2.e();
        String text = String.valueOf(flag);
        String[] array = new String[] {"Increase first packet size", text};
        return f7.q.p((Object[]) array);
    }
}
