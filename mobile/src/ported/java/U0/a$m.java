package U0;

/** FilteringConfigProvider.kt */
public final class a$m extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.management.filtering.a$c$f e;

    public a$m(com.adguard.android.management.filtering.a$c$f item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        com.adguard.android.management.filtering.a$c$f item = this.e;
        boolean flag = item.l();
        String text = String.valueOf(flag);
        String[] array = new String[] {"Remove X-Client data header", text};
        return f7.q.p((Object[]) array);
    }
}
