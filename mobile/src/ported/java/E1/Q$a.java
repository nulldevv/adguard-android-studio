package E1;

/** ProtectionSettingsStorageImpl.kt */
public final class Q$a extends kotlin.jvm.internal.r implements t7.a {
    public final E1.Q e;

    public Q$a(E1.Q item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        E1.Q item = this.e;
        l4.c item2 = E1.Q.a(item);
        l4.e item3 = item2.s();
        l4.e item4 = item3.b("certs");
        return item4.a();
    }
}
