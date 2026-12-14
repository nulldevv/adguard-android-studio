package O0;

/** FilteringConfigProvider.kt */
public final class a$u extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.management.filtering.a$c$f e;

    public a$u(com.adguard.android.management.filtering.a$c$f item) {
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
        int value = item2.a();
        String text = String.valueOf(value);
        String[] array = new String[] {"Client hello split fragment size", text};
        return n6.q.p((Object[]) array);
    }
}
