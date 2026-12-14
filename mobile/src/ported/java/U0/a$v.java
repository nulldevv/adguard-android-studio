package U0;

/** FilteringConfigProvider.kt */
public final class a$v extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.management.filtering.a$c$f e;

    public a$v(com.adguard.android.management.filtering.a$c$f item) {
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
        com.adguard.android.management.filtering.ClientHelloSplitStrategy clientHelloSplitStrategy = item2.b();
        String text = String.valueOf((Object) clientHelloSplitStrategy);
        String[] array = new String[] {"Client hello split strategy", text};
        return f7.q.p((Object[]) array);
    }
}
