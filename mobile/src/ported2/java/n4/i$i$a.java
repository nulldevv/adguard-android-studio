package n4;

/** MigrationManagerImpl.kt */
public final class i$i$a extends kotlin.jvm.internal.r implements t7.a {
    public final n4.n e;

    public i$i$a(n4.n item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        n4.n item = this.e;
        int value = item.b();
        String text = String.valueOf(value);
        String[] array = new String[] {"ID", text};
        return f7.q.p((Object[]) array);
    }
}
