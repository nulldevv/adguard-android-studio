package I0;

/** PrivateBrowserManagerImpl.kt */
public final class b$c extends kotlin.jvm.internal.r implements B6.a {
    public static final I0.b$c e;

    static {
        I0.b$c item = new I0.b$c();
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
        t4.b item = t4.b.a;
        java.util.List list = item.e("/preset/popular_websites.txt", true);
        if (list != null) {
            return list;
        }
        return n6.q.m();
    }
}
