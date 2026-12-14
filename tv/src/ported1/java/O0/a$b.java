package O0;

/** FilteringConfigProvider.kt */
public final class a$b extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.management.filtering.a$c e;

    public a$b(com.adguard.android.management.filtering.a$c item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        com.adguard.android.management.filtering.a$c item = this.e;
        com.adguard.android.storage.FilteringQuality filteringQuality = item.c();
        String text = String.valueOf((Object) filteringQuality);
        String[] array = new String[] {"Filtering quality", text};
        return n6.q.p((Object[]) array);
    }
}
