package e3;

/** IntegrationEmbryo.kt */
public final class b$d extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public b$d(Object object) {
        super(1, object, e3.b.class, "provideBundleSync", "provideBundleSync(B)Landroid/os/Bundle;", 0);
    }

    public final android.os.Bundle b(byte value) {
        Object object = this.receiver;
        e3.b item = (e3.b) object;
        return item.wb(value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        byte value = number.byteValue();
        android.os.Bundle bundle = this.b(value);
        return bundle;
    }
}
