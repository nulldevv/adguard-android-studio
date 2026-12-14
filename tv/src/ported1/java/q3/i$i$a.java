package q3;

/** MigrationManagerImpl.kt */
public final class i$i$a extends kotlin.jvm.internal.r implements B6.a {
    public final q3.n e;

    public i$i$a(q3.n item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        q3.n item = this.e;
        int value = item.b();
        String text = String.valueOf(value);
        String[] array = new String[] {"ID", text};
        return n6.q.p((Object[]) array);
    }
}
