package U0;

/** FilteringConfigProvider.kt */
public final class a$c extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.management.filtering.a$c e;

    public a$c(com.adguard.android.management.filtering.a$c item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        com.adguard.android.management.filtering.a$c item = this.e;
        boolean flag = item.b();
        String text = String.valueOf(flag);
        String[] array = new String[] {"Browsing security enabled", text};
        return f7.q.p((Object[]) array);
    }
}
