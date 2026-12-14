package O0;

/** PrivateBrowserManagerImpl.kt */
public final class b$c extends kotlin.jvm.internal.r implements t7.a {
    public static final O0.b$c e;

    static {
        O0.b$c item = new O0.b$c();
        e = item;
    }

    public b$c() {
        super(0);
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        x5.b item = x5.b.a;
        java.util.List list = item.e("/preset/popular_websites.txt", true);
        if (list != null) {
            return list;
        }
        return f7.q.m();
    }
}
